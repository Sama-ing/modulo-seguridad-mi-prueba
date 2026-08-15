package com.umg.seguridad.service;

import com.umg.seguridad.entity.Sucursal;

import java.util.List;

/**
 * Reglas de negocio del mantenimiento Sucursal.
 * TODO: aplicar validaciones de negocio, integridad referencial y
 * verificar permisos (Consultar/Alta/Baja/Cambio/Imprimir/Exportar) segun el ROL autenticado.
 */
public interface SucursalService {

    List<Sucursal> findAll();

    Sucursal findById(Integer id);

    Sucursal create(Sucursal sucursal);

    Sucursal update(Integer id, Sucursal sucursal);

    void delete(Integer id);
}
