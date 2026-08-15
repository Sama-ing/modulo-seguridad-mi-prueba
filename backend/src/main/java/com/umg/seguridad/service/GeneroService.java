package com.umg.seguridad.service;

import com.umg.seguridad.entity.Genero;

import java.util.List;

/**
 * Reglas de negocio del mantenimiento Genero.
 * TODO: aplicar validaciones de negocio, integridad referencial y
 * verificar permisos (Consultar/Alta/Baja/Cambio/Imprimir/Exportar) segun el ROL autenticado.
 */
public interface GeneroService {

    List<Genero> findAll();

    Genero findById(Integer id);

    Genero create(Genero genero);

    Genero update(Integer id, Genero genero);

    void delete(Integer id);
}
