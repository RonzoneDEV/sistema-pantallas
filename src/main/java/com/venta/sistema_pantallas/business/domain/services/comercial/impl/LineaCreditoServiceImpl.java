package com.venta.sistema_pantallas.business.domain.services.comercial.impl;

import com.venta.sistema_pantallas.business.api.dtos.comercial.LineaCreditoRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.comercial.LineaCreditoResponseDto;
import com.venta.sistema_pantallas.business.api.exceptions.ConflictoNegocioException;
import com.venta.sistema_pantallas.business.api.exceptions.RecursoNoEncontradoException;
import com.venta.sistema_pantallas.business.api.exceptions.ReglaNegocioException;
import com.venta.sistema_pantallas.business.data.entities.comercial.ClientePunto;
import com.venta.sistema_pantallas.business.data.entities.comercial.LineaCredito;
import com.venta.sistema_pantallas.business.data.entities.enums.EstadoLineaCredito;
import com.venta.sistema_pantallas.business.data.repositories.comercial.ClientePuntoRepository;
import com.venta.sistema_pantallas.business.data.repositories.comercial.LineaCreditoRepository;
import com.venta.sistema_pantallas.business.domain.mappers.comercial.LineaCreditoMapper;
import com.venta.sistema_pantallas.business.domain.services.comercial.LineaCreditoService;
import com.venta.sistema_pantallas.business.domain.utils.PaginacionHelper;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;
import java.util.List;

@Slf4j
@Service
@RequiredArgsConstructor
public class LineaCreditoServiceImpl implements LineaCreditoService {

    private static final List<String> CAMPOS_ORDENAMIENTO = List.of(
            "idLineaCredito", "montoMaximo", "saldoUtilizado", "estado", "fechaAprobacion"
    );

    private final LineaCreditoRepository lineaCreditoRepository;
    private final ClientePuntoRepository clientePuntoRepository;
    private final LineaCreditoMapper lineaCreditoMapper;

    @Override
    @Transactional
    public LineaCreditoResponseDto crear(LineaCreditoRequestDto request) {
        ClientePunto clientePunto = clientePuntoRepository.findById(request.getIdClientePunto())
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró un cliente PUNTO con ID: " + request.getIdClientePunto()));

        if (!Boolean.TRUE.equals(clientePunto.getEstado())) {
            throw new ReglaNegocioException("No se puede asignar línea de crédito a un cliente inactivo.");
        }

        if (lineaCreditoRepository.existsByClientePuntoIdCliente(clientePunto.getIdCliente())) {
            throw new ConflictoNegocioException(
                    "El cliente PUNTO con ID " + clientePunto.getIdCliente() + " ya posee una línea de crédito.");
        }

        if (request.getMontoMaximo() == null || request.getMontoMaximo().compareTo(BigDecimal.ZERO) <= 0) {
            throw new ReglaNegocioException("El monto máximo de crédito debe ser mayor a cero.");
        }

        LineaCredito linea = LineaCredito.builder()
                .clientePunto(clientePunto)
                .montoMaximo(request.getMontoMaximo().setScale(2, RoundingMode.HALF_UP))
                .saldoUtilizado(BigDecimal.ZERO.setScale(2, RoundingMode.HALF_UP))
                .estado(EstadoLineaCredito.ACTIVA)
                .fechaAprobacion(request.getFechaAprobacion() != null ? request.getFechaAprobacion() : LocalDate.now())
                .build();

        LineaCredito guardada = lineaCreditoRepository.save(linea);
        log.info("Línea de crédito #{} creada para ClientePunto ID {} por monto {}",
                guardada.getIdLineaCredito(), clientePunto.getIdCliente(), guardada.getMontoMaximo());

        return lineaCreditoMapper.toResponseDto(guardada);
    }

    @Override
    @Transactional(readOnly = true)
    public LineaCreditoResponseDto buscarPorId(Long id) {
        LineaCredito linea = lineaCreditoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró la línea de crédito con ID: " + id));
        return lineaCreditoMapper.toResponseDto(linea);
    }

    @Override
    @Transactional(readOnly = true)
    public LineaCreditoResponseDto buscarPorClientePunto(Long idClientePunto) {
        LineaCredito linea = lineaCreditoRepository.findByClientePuntoIdCliente(idClientePunto)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "El cliente PUNTO con ID " + idClientePunto + " no tiene una línea de crédito asignada."));
        return lineaCreditoMapper.toResponseDto(linea);
    }

    @Override
    @Transactional(readOnly = true)
    public Page<LineaCreditoResponseDto> listarPaginado(
            EstadoLineaCredito estado,
            int pagina,
            int tamanio,
            String ordenarPor,
            String direccion
    ) {
        Pageable pageable = PaginacionHelper.crearPageable(
                pagina, tamanio, ordenarPor, direccion, CAMPOS_ORDENAMIENTO, "idLineaCredito");

        return lineaCreditoRepository
                .buscarPaginado(estado, pageable)
                .map(lineaCreditoMapper::toResponseDto);
    }

    @Override
    @Transactional
    public LineaCreditoResponseDto actualizarMontoMaximo(Long id, BigDecimal nuevoMontoMaximo) {
        if (nuevoMontoMaximo == null || nuevoMontoMaximo.compareTo(BigDecimal.ZERO) <= 0) {
            throw new ReglaNegocioException("El nuevo monto máximo debe ser mayor a cero.");
        }

        LineaCredito linea = lineaCreditoRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró la línea de crédito con ID: " + id));

        BigDecimal montoEscala = nuevoMontoMaximo.setScale(2, RoundingMode.HALF_UP);
        if (montoEscala.compareTo(linea.getSaldoUtilizado()) < 0) {
            throw new ReglaNegocioException(
                    "El monto máximo (" + montoEscala + ") no puede ser menor al saldo actualmente utilizado ("
                            + linea.getSaldoUtilizado() + ").");
        }

        linea.setMontoMaximo(montoEscala);
        LineaCredito actualizada = lineaCreditoRepository.save(linea);

        log.info("Línea de crédito #{} actualizada a monto máximo {}", id, montoEscala);
        return lineaCreditoMapper.toResponseDto(actualizada);
    }

    @Override
    @Transactional
    public LineaCreditoResponseDto cambiarEstado(Long id, EstadoLineaCredito estado) {
        LineaCredito linea = lineaCreditoRepository.findByIdForUpdate(id)
                .orElseThrow(() -> new RecursoNoEncontradoException(
                        "No se encontró la línea de crédito con ID: " + id));

        linea.setEstado(estado);
        LineaCredito actualizada = lineaCreditoRepository.save(linea);

        log.info("Estado de línea de crédito #{} cambiado a {}", id, estado);
        return lineaCreditoMapper.toResponseDto(actualizada);
    }
}
