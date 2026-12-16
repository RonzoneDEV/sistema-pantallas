package com.venta.sistema_pantallas.business.domain.services.comercial.impl;

import com.venta.sistema_pantallas.business.api.dtos.comercial.AbonoCuentaCobrarRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.CuentaPorCobrarResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.ConflictoNegocioException;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.api.exceptions.ReglaNegocioException;
import com.venta.sistema_pantallas.business.data.entities.comercial.CuentaPorCobrar;
import com.venta.sistema_pantallas.business.data.entities.comercial.LineaCredito;
import com.venta.sistema_pantallas.business.data.entities.comercial.Pago;
import com.venta.sistema_pantallas.business.data.entities.comercial.TurnoCaja;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoCuentaPorCobrar;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoTurnoCaja;
import com.venta.sistema_pantallas.business.data.entities.enums.MedioPago;
import com.venta.sistema_pantallas.business.data.entities.enums.TipoOperacionPago;
import com.venta.sistema_pantallas.business.data.repositories.comercial.CuentaPorCobrarRepository;
import com.venta.sistema_pantallas.business.data.repositories.comercial.LineaCreditoRepository;
import com.venta.sistema_pantallas.business.data.repositories.comercial.PagoRepository;
import com.venta.sistema_pantallas.business.data.repositories.comercial.TurnoCajaRepository;
import com.venta.sistema_pantallas.business.domain.mappers.comercial.CuentaPorCobrarMapper;
import com.venta.sistema_pantallas.business.domain.services.comercial.CuentaPorCobrarService;
import com.venta.sistema_pantallas.business.domain.utils.PaginacionHelper;
import com.venta.sistema_pantallas.security.UsuarioActualService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class CuentaPorCobrarServiceImpl implements CuentaPorCobrarService {

    private static final List<String> CAMPOS_ORDENAMIENTO = List.of(
            "idCuentaCobrar", "fechaVencimiento", "montoOriginal", "saldoPendiente", "estado"
    );

    private final CuentaPorCobrarRepository cuentaPorCobrarRepository;
    private final LineaCreditoRepository lineaCreditoRepository;
    private final TurnoCajaRepository turnoCajaRepository;
    private final PagoRepository pagoRepository;
    private final CuentaPorCobrarMapper cuentaPorCobrarMapper;
    private final UsuarioActualService usuarioActualService;

    @Override
    @Transactional(readOnly = true)
    public CuentaPorCobrarResponseDto buscarPorId(Long id) {
        CuentaPorCobrar cxc = cuentaPorCobrarRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró la cuenta por cobrar con ID: " + id));
        return cuentaPorCobrarMapper.toResponseDto(cxc);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<CuentaPorCobrarResponseDto> listarPaginado(
            Long idCliente,
            EstadoCuentaPorCobrar estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    ) {
        Pageable pageable = PaginacionHelper.crearPageable(
                pagina, tamanio, ordenarPor, direccion, CAMPOS_ORDENAMIENTO, "idCuentaCobrar");

        return cuentaPorCobrarRepository
                .buscarPaginado(idCliente, estado, pageable)
                .map(cuentaPorCobrarMapper::toResponseDto);
    }

    @Override
    @Transactional
    public CuentaPorCobrarResponseDto registrarAbono(Long idCuentaCobrar, AbonoCuentaCobrarRequestDto request) {
        CuentaPorCobrar cxc = cuentaPorCobrarRepository.findByIdForUpdate(idCuentaCobrar)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró la cuenta por cobrar con ID: " + idCuentaCobrar));

        if (cxc.getEstado() == EstadoCuentaPorCobrar.PAGADA) {
            throw new ConflictoNegocioException("La cuenta por cobrar #" + idCuentaCobrar + " ya se encuentra pagada.");
        }

        if (request.getMedioPago() == MedioPago.SALDO_CONSIGNACION) {
            throw new ReglaNegocioException("No se puede abonar una cuenta por cobrar con SALDO_CONSIGNACION.");
        }

        if ((request.getMedioPago() == MedioPago.YAPE_PLIN || request.getMedioPago() == MedioPago.TRANSFERENCIA)
                && (request.getReferenciaOperacion() == null || request.getReferenciaOperacion().isBlank())) {
            throw new ReglaNegocioException(
                    "Los abonos por " + request.getMedioPago() + " requieren número de referencia de operación.");
        }

        BigDecimal montoAbono = request.getMonto().setScale(2, RoundingMode.HALF_UP);
        if (montoAbono.compareTo(cxc.getSaldoPendiente()) > 0) {
            throw new ReglaNegocioException(
                    "El monto del abono (" + montoAbono + ") supera el saldo pendiente (" + cxc.getSaldoPendiente() + ").");
        }

        TurnoCaja turnoAbierto = turnoCajaRepository
                .findFirstByUsuarioIdUsuarioAndEstadoOrderByFechaAperturaDesc(
                        usuarioActualService.obtenerIdUsuario(), EstadoTurnoCaja.ABIERTO)
                .orElseThrow(() -> new ReglaNegocioException(
                        "El usuario con ID " + usuarioActualService.obtenerIdUsuario() + " debe tener un turno de caja ABIERTO para registrar abonos."));

        BigDecimal nuevoSaldo = cxc.getSaldoPendiente().subtract(montoAbono).setScale(2, RoundingMode.HALF_UP);
        cxc.setSaldoPendiente(nuevoSaldo);
        cxc.setEstado(nuevoSaldo.compareTo(BigDecimal.ZERO) == 0
                ? EstadoCuentaPorCobrar.PAGADA
                : EstadoCuentaPorCobrar.PARCIAL);

        CuentaPorCobrar cxcActualizada = cuentaPorCobrarRepository.save(cxc);

        // Liberar saldo utilizado en la línea de crédito del cliente punto
        lineaCreditoRepository.findByClientePuntoIdForUpdate(cxc.getCliente().getIdCliente())
                .ifPresent(linea -> {
                    BigDecimal saldoUtilizadoNuevo = linea.getSaldoUtilizado().subtract(montoAbono);
                    if (saldoUtilizadoNuevo.compareTo(BigDecimal.ZERO) < 0) {
                        saldoUtilizadoNuevo = BigDecimal.ZERO;
                    }
                    linea.setSaldoUtilizado(saldoUtilizadoNuevo.setScale(2, RoundingMode.HALF_UP));
                    lineaCreditoRepository.save(linea);
                });

        Pago pago = Pago.builder()
                .turnoCaja(turnoAbierto)
                .cuentaPorCobrar(cxcActualizada)
                .tipoOperacion(TipoOperacionPago.ABONO_CREDITO)
                .medioPago(request.getMedioPago())
                .monto(montoAbono)
                .referenciaOperacion(request.getReferenciaOperacion() != null
                        ? request.getReferenciaOperacion().trim()
                        : null)
                .fechaPago(LocalDateTime.now())
                .build();
        pagoRepository.save(pago);

        log.info("Abono de {} registrado en cuenta por cobrar #{} - Nuevo saldo: {}",
                montoAbono, idCuentaCobrar, nuevoSaldo);

        return cuentaPorCobrarMapper.toResponseDto(cxcActualizada);
    }
}
