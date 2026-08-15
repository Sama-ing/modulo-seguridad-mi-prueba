package com.umg.seguridad.service;

import com.umg.seguridad.entity.RoleOpcion;

import java.util.List;

/**
 * Logica de la pantalla "Asignar Opciones a un Rol" (seccion 9.10 del enunciado):
 * carga la matriz de permisos de un ROL para un MODULO y guarda los cambios.
 */
public interface RoleOpcionService {

    List<RoleOpcion> obtenerMatrizPermisos(Integer idRole, Integer idModulo);

    List<RoleOpcion> guardarMatrizPermisos(Integer idRole, Integer idModulo, List<RoleOpcion> permisos);
}
