package com.umg.seguridad.service.impl;

import com.umg.seguridad.dto.request.LoginRequest;
import com.umg.seguridad.dto.request.LoginResponse;
import com.umg.seguridad.dto.request.UsuarioAutenticadoDTO;
import com.umg.seguridad.entity.Empresa;
import com.umg.seguridad.entity.StatusUsuario;
import com.umg.seguridad.entity.TipoAcceso;
import com.umg.seguridad.entity.Usuario;
import com.umg.seguridad.exception.CredencialesInvalidasException;
import com.umg.seguridad.exception.CuentaBloqueadaException;
import com.umg.seguridad.exception.CuentaInactivaException;
import com.umg.seguridad.repository.StatusUsuarioRepository;
import com.umg.seguridad.repository.UsuarioRepository;
import com.umg.seguridad.security.JwtUtil;
import com.umg.seguridad.service.AuthService;
import com.umg.seguridad.service.BitacoraService;
import com.umg.seguridad.service.PasswordSecurityService;
import com.umg.seguridad.service.RbacMenuService;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.time.temporal.ChronoUnit;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class AuthServiceImpl implements AuthService {

    private static final int MAX_INTENTOS_DEFECTO = 5;

    private final UsuarioRepository usuarioRepository;
    private final StatusUsuarioRepository statusUsuarioRepository;
    private final PasswordSecurityService passwordSecurityService;
    private final BitacoraService bitacoraService;
    private final RbacMenuService rbacMenuService;
    private final JwtUtil jwtUtil;

    @Override
    @Transactional
    public LoginResponse login(LoginRequest request, HttpServletRequest httpRequest) {

        Usuario usuario = usuarioRepository.findByIdUsuario(request.getIdUsuario()).orElse(null);

        if (usuario == null) {
            bitacoraService.registrar(request.getIdUsuario(), TipoAcceso.USUARIO_NO_EXISTE, httpRequest, null);
            throw new CredencialesInvalidasException("Usuario o password incorrectos");
        }

        if (usuario.getStatusUsuario().getIdStatusUsuario() == StatusUsuario.INACTIVO) {
            bitacoraService.registrar(usuario.getIdUsuario(), TipoAcceso.USUARIO_INACTIVO, httpRequest, null);
            throw new CuentaInactivaException("El usuario se encuentra inactivo");
        }

        if (usuario.getStatusUsuario().getIdStatusUsuario() == StatusUsuario.BLOQUEADO) {
            bitacoraService.registrar(usuario.getIdUsuario(), TipoAcceso.BLOQUEADO_INTENTOS_EXCEDIDOS, httpRequest, null);
            throw new CuentaBloqueadaException("La cuenta se encuentra bloqueada. Contacte al administrador.");
        }

        if (!passwordSecurityService.matches(request.getPassword(), usuario.getPassword())) {
            int intentos = (usuario.getIntentosDeAcceso() == null ? 0 : usuario.getIntentosDeAcceso()) + 1;
            usuario.setIntentosDeAcceso(intentos);

            int maxIntentos = obtenerMaxIntentos(usuario);

            if (intentos >= maxIntentos) {
                usuario.setStatusUsuario(statusUsuarioRepository.getReferenceById(StatusUsuario.BLOQUEADO));
                usuarioRepository.save(usuario);
                bitacoraService.registrar(usuario.getIdUsuario(), TipoAcceso.BLOQUEADO_INTENTOS_EXCEDIDOS, httpRequest, null);
                throw new CuentaBloqueadaException("La cuenta ha sido bloqueada por exceder el numero de intentos permitidos");
            }

            usuarioRepository.save(usuario);
            bitacoraService.registrar(usuario.getIdUsuario(), TipoAcceso.BLOQUEADO_PASSWORD_INCORRECTO, httpRequest, null);
            throw new CredencialesInvalidasException("Usuario o password incorrectos");
        }

        if (passwordSecurityService.isLegacyMd5Hash(usuario.getPassword())) {
            usuario.setPassword(passwordSecurityService.encode(request.getPassword()));
        }

        verificarCaducidadPassword(usuario);

        String sesion = UUID.randomUUID().toString();

        usuario.setIntentosDeAcceso(0);
        usuario.setUltimaFechaIngreso(LocalDateTime.now());
        usuario.setSesionActual(sesion);
        usuarioRepository.save(usuario);

        bitacoraService.registrar(usuario.getIdUsuario(), TipoAcceso.ACCESO_CONCEDIDO, httpRequest, sesion);

        String token = jwtUtil.generateToken(usuario.getIdUsuario(), String.valueOf(usuario.getRole().getIdRole()));

        UsuarioAutenticadoDTO usuarioDTO = new UsuarioAutenticadoDTO(
                usuario.getIdUsuario(),
                usuario.getNombre(),
                usuario.getApellido(),
                usuario.getCorreoElectronico(),
                usuario.getRole().getNombre(),
                usuario.getRequiereCambiarPassword() != null && usuario.getRequiereCambiarPassword() == 1
        );

        return new LoginResponse(token, usuarioDTO, rbacMenuService.buildMenu(usuario.getRole().getIdRole()));
    }

    @Override
    @Transactional
    public void logout(String idUsuario, HttpServletRequest httpRequest) {
        usuarioRepository.findByIdUsuario(idUsuario).ifPresent(usuario -> {
            String sesion = usuario.getSesionActual();
            usuario.setSesionActual(null);
            usuarioRepository.save(usuario);
            bitacoraService.registrar(idUsuario, TipoAcceso.CIERRE_SESION, httpRequest, sesion);
        });
    }

    private int obtenerMaxIntentos(Usuario usuario) {
        Empresa empresa = usuario.getSucursal() != null ? usuario.getSucursal().getEmpresa() : null;
        if (empresa != null && empresa.getPasswordIntentosAntesDeBloquear() != null) {
            return empresa.getPasswordIntentosAntesDeBloquear();
        }
        return MAX_INTENTOS_DEFECTO;
    }

    private void verificarCaducidadPassword(Usuario usuario) {
        Empresa empresa = usuario.getSucursal() != null ? usuario.getSucursal().getEmpresa() : null;

        if (empresa == null || empresa.getPasswordCantidadCaducidadDias() == null) {
            return;
        }
        if (usuario.getUltimaFechaCambioPassword() == null) {
            return;
        }

        long diasTranscurridos = ChronoUnit.DAYS.between(usuario.getUltimaFechaCambioPassword(), LocalDateTime.now());

        if (diasTranscurridos >= empresa.getPasswordCantidadCaducidadDias()) {
            usuario.setRequiereCambiarPassword(1);
        }
    }
}