package com.umg.seguridad.service;

import com.umg.seguridad.entity.Modulo;

import java.util.List;

/**
 * Reglas de negocio del mantenimiento Modulo.
 * TODO: aplicar validaciones de negocio, integridad referencial y
 * verificar permisos (Consultar/Alta/Baja/Cambio/Imprimir/Exportar) segun el ROL autenticado.
 */
public interface ModuloService {

    List<Modulo> findAll();

    Modulo findById(Integer id);

    Modulo create(Modulo modulo);

    Modulo update(Integer id, Modulo modulo);

    void delete(Integer id);
}
