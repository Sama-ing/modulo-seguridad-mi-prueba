package com.umg.seguridad.service;

import com.umg.seguridad.entity.Empresa;

import java.util.List;

/**
 * Reglas de negocio del mantenimiento Empresa.
 * TODO: aplicar validaciones de negocio, integridad referencial y
 * verificar permisos (Consultar/Alta/Baja/Cambio/Imprimir/Exportar) segun el ROL autenticado.
 */
public interface EmpresaService {

    List<Empresa> findAll();

    Empresa findById(Integer id);

    Empresa create(Empresa empresa);

    Empresa update(Integer id, Empresa empresa);

    void delete(Integer id);
}
