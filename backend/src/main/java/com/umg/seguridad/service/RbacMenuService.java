package com.umg.seguridad.service;

import com.umg.seguridad.dto.request.MenuDTO;
import com.umg.seguridad.dto.request.ModuloDTO;
import com.umg.seguridad.dto.request.OpcionDTO;
import com.umg.seguridad.entity.Menu;
import com.umg.seguridad.entity.Modulo;
import com.umg.seguridad.entity.Opcion;
import com.umg.seguridad.entity.RoleOpcion;
import com.umg.seguridad.repository.MenuRepository;
import com.umg.seguridad.repository.ModuloRepository;
import com.umg.seguridad.repository.OpcionRepository;
import com.umg.seguridad.repository.RoleOpcionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

/**
 * NOTA DE NOMBRE: ya existe un "MenuService" en este proyecto (CRUD
 * generico para la pantalla de mantenimiento de Menus). Esta clase es
 * DISTINTA a proposito -- construye el arbol Modulo->Menu->Opcion ya
 * FILTRADO por los permisos del rol autenticado, para el login (RBAC).
 * Una opcion solo aparece si el rol tiene fila en ROLE_OPCION para ella.
 */
@Service
@RequiredArgsConstructor
public class RbacMenuService {

    private final ModuloRepository moduloRepository;
    private final MenuRepository menuRepository;
    private final OpcionRepository opcionRepository;
    private final RoleOpcionRepository roleOpcionRepository;

    public List<ModuloDTO> buildMenu(Integer idRole) {

        Map<Integer, RoleOpcion> permisosPorOpcion = roleOpcionRepository.findByRole_IdRole(idRole)
                .stream()
                .collect(Collectors.toMap(ro -> ro.getOpcion().getIdOpcion(), Function.identity()));

        List<ModuloDTO> resultado = new ArrayList<>();

        for (Modulo modulo : moduloRepository.findAllByOrderByOrdenMenuAsc()) {

            List<MenuDTO> menusPermitidos = new ArrayList<>();

            for (Menu menu : menuRepository.findByModulo_IdModuloOrderByOrdenMenuAsc(modulo.getIdModulo())) {

                List<OpcionDTO> opcionesPermitidas = new ArrayList<>();

                for (Opcion opcion : opcionRepository.findByMenu_IdMenuOrderByOrdenMenuAsc(menu.getIdMenu())) {
                    RoleOpcion permiso = permisosPorOpcion.get(opcion.getIdOpcion());
                    if (permiso == null) {
                        continue;
                    }
                    opcionesPermitidas.add(new OpcionDTO(
                            opcion.getIdOpcion(),
                            opcion.getNombre(),
                            opcion.getPagina(),
                            opcion.getOrdenMenu(),
                            Boolean.TRUE.equals(permiso.getAlta()),
                            Boolean.TRUE.equals(permiso.getBaja()),
                            Boolean.TRUE.equals(permiso.getCambio()),
                            Boolean.TRUE.equals(permiso.getImprimir()),
                            Boolean.TRUE.equals(permiso.getExportar())
                    ));
                }

                if (!opcionesPermitidas.isEmpty()) {
                    menusPermitidos.add(new MenuDTO(menu.getIdMenu(), menu.getNombre(), menu.getOrdenMenu(), opcionesPermitidas));
                }
            }

            if (!menusPermitidos.isEmpty()) {
                resultado.add(new ModuloDTO(modulo.getIdModulo(), modulo.getNombre(), modulo.getOrdenMenu(), menusPermitidos));
            }
        }

        return resultado;
    }
}
