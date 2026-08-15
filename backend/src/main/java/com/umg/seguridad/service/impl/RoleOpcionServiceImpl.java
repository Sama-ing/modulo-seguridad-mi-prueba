package com.umg.seguridad.service.impl;

import com.umg.seguridad.entity.RoleOpcion;
import com.umg.seguridad.repository.RoleOpcionRepository;
import com.umg.seguridad.service.RoleOpcionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class RoleOpcionServiceImpl implements RoleOpcionService {

    private final RoleOpcionRepository roleOpcionRepository;

    @Override
    public List<RoleOpcion> obtenerMatrizPermisos(Integer idRole, Integer idModulo) {
        // TODO: si no existen registros ROLE_OPCION para este Role+Modulo,
        // generar una fila por cada OPCION del modulo con todos los permisos en false.
        return roleOpcionRepository.findByRole_IdRoleAndOpcion_Menu_Modulo_IdModulo(idRole, idModulo);
    }

    @Override
    public List<RoleOpcion> guardarMatrizPermisos(Integer idRole, Integer idModulo, List<RoleOpcion> permisos) {
        // TODO: validar que cada permiso pertenezca realmente al idRole/idModulo antes de guardar
        return roleOpcionRepository.saveAll(permisos);
    }
}
