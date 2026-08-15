package com.umg.seguridad.service;

import com.umg.seguridad.entity.StatusUsuario;

import java.util.List;

/**
 * Reglas de negocio del mantenimiento StatusUsuario.
 * TODO: aplicar validaciones de negocio, integridad referencial y
 * verificar permisos (Consultar/Alta/Baja/Cambio/Imprimir/Exportar) segun el ROL autenticado.
 */
public interface StatusUsuarioService {

    List<StatusUsuario> findAll();

    StatusUsuario findById(Integer id);

    StatusUsuario create(StatusUsuario statusUsuario);

    StatusUsuario update(Integer id, StatusUsuario statusUsuario);

    void delete(Integer id);
}
