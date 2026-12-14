package com.venta.sistema_pantallas.business.domain.services.seguridad;

import com.venta.sistema_pantallas.business.api.dtos.seguridad.AuthResponseDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.LoginRequestDto;
import com.venta.sistema_pantallas.business.api.dtos.seguridad.UsuarioResponseDto;

public interface AuthService {

    AuthResponseDto login(LoginRequestDto request);

    UsuarioResponseDto perfilActual(String username);
}
