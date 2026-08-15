package com.umg.seguridad.service;

import com.umg.seguridad.entity.Usuario;

import java.util.List;

/**
 * Reglas de negocio del mantenimiento Usuario.
 * TODO: aplicar validaciones de negocio, integridad referencial y
 * verificar permisos (Consultar/Alta/Baja/Cambio/Imprimir/Exportar) segun el ROL autenticado.
 */
public interface UsuarioService {

    List<Usuario> findAll();

    Usuario findById(String id);

    Usuario create(Usuario usuario);

    Usuario update(String id, Usuario usuario);

    void delete(String id);
}
