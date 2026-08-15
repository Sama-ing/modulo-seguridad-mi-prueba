package com.umg.seguridad.repository;

import com.umg.seguridad.entity.RoleOpcion;
import com.umg.seguridad.entity.RoleOpcionId;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

// <RoleOpcion, RoleOpcionId> -- el segundo tipo es la clase de ID
// COMPUESTO que vimos en las entidades, no un Integer simple.
public interface RoleOpcionRepository extends JpaRepository<RoleOpcion, RoleOpcionId> {

    // Todos los permisos (filas de ROLE_OPCION) que tiene un rol especifico.
    // Esta es LA consulta que responde "que puede hacer este rol".
    List<RoleOpcion> findByRole_IdRole(Integer idRole);

    // Usada por la pantalla "Asignar Opciones a un Rol" (seccion 9.10):
    // permisos de un ROL, filtrados solo a las opciones que pertenecen a
    // un MODULO especifico. Navega Opcion -> Menu -> Modulo con guiones
    // bajos. Antes se llamaba findByRoleIdAndOpcionMenuModuloId(Long,Long)
    // y no existia -- el nombre no seguia la convencion de Spring Data
    // ademas de usar el tipo de dato incorrecto (Long en vez de Integer).
    List<RoleOpcion> findByRole_IdRoleAndOpcion_Menu_Modulo_IdModulo(Integer idRole, Integer idModulo);
}