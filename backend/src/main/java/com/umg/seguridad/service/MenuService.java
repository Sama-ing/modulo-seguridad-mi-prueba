package com.umg.seguridad.service;

import com.umg.seguridad.entity.Menu;

import java.util.List;

/**
 * Reglas de negocio del mantenimiento Menu.
 * TODO: aplicar validaciones de negocio, integridad referencial y
 * verificar permisos (Consultar/Alta/Baja/Cambio/Imprimir/Exportar) segun el ROL autenticado.
 */
public interface MenuService {

    List<Menu> findAll();

    Menu findById(Integer id);

    Menu create(Menu menu);

    Menu update(Integer id, Menu menu);

    void delete(Integer id);
}
