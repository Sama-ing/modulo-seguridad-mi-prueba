package com.umg.seguridad.service;

import com.umg.seguridad.entity.BitacoraAcceso;
import com.umg.seguridad.entity.TipoAcceso;
import com.umg.seguridad.repository.BitacoraAccesoRepository;
import com.umg.seguridad.repository.TipoAccesoRepository;
import com.umg.seguridad.util.RequestMetadataUtil;
import jakarta.servlet.http.HttpServletRequest;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

/**
 * Registra cada intento de acceso (exitoso o fallido) en BITACORA_ACCESO,
 * usando el catalogo real TIPO_ACCESO (no strings libres).
 * Requerimiento #2 y Prueba #5 del CU-001.
 */
@Service
@RequiredArgsConstructor
public class BitacoraService {

    private final BitacoraAccesoRepository bitacoraAccesoRepository;
    private final TipoAccesoRepository tipoAccesoRepository;

    public void registrar(String idUsuario, int idTipoAcceso, HttpServletRequest request, String sesion) {
        TipoAcceso tipoAcceso = tipoAccesoRepository.findById(idTipoAcceso)
                .orElseThrow(() -> new IllegalStateException("Catalogo TIPO_ACCESO no inicializado: " + idTipoAcceso));

        String userAgent = request.getHeader("User-Agent");

        BitacoraAcceso registro = new BitacoraAcceso();
        registro.setIdUsuario(idUsuario);
        registro.setTipoAcceso(tipoAcceso);
        registro.setFechaAcceso(LocalDateTime.now());
        registro.setHttpUserAgent(userAgent);
        registro.setDireccionIp(RequestMetadataUtil.getClientIp(request));
        registro.setAcceso(tipoAcceso.getNombre());
        registro.setSistemaOperativo(RequestMetadataUtil.getSistemaOperativo(userAgent));
        registro.setDispositivo(RequestMetadataUtil.getDispositivo(userAgent));
        registro.setBrowser(RequestMetadataUtil.getBrowser(userAgent));
        registro.setSesion(sesion);

        bitacoraAccesoRepository.save(registro);
    }
}
