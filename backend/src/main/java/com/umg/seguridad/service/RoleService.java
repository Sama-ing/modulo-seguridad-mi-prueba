package com.umg.seguridad.service;

import com.umg.seguridad.entity.Role;

import java.util.List;

/**
 * Reglas de negocio del mantenimiento Role.
 * TODO: aplicar validaciones de negocio, integridad referencial y
 * verificar permisos (Consultar/Alta/Baja/Cambio/Imprimir/Exportar) segun el ROL autenticado.
 */
public interface RoleService {

    List<Role> findAll();

    Role findById(Integer id);

    Role create(Role role);

    Role update(Integer id, Role role);

    void delete(Integer id);
}
