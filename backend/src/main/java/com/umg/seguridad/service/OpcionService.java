package com.umg.seguridad.service;

import com.umg.seguridad.entity.Opcion;

import java.util.List;

/**
 * Reglas de negocio del mantenimiento Opcion.
 * TODO: aplicar validaciones de negocio, integridad referencial y
 * verificar permisos (Consultar/Alta/Baja/Cambio/Imprimir/Exportar) segun el ROL autenticado.
 */
public interface OpcionService {

    List<Opcion> findAll();

    Opcion findById(Integer id);

    Opcion create(Opcion opcion);

    Opcion update(Integer id, Opcion opcion);

    void delete(Integer id);
}
