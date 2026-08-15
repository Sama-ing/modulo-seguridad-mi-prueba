package com.umg.seguridad.controller;

import com.umg.seguridad.entity.RoleOpcion;
import com.umg.seguridad.service.RoleOpcionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/** Pantalla "Asignar Opciones a un Rol" (seccion 9.10). */
@RestController
@RequestMapping("/api/role-opcion")
@RequiredArgsConstructor
public class RoleOpcionController {

    private final RoleOpcionService roleOpcionService;

    @GetMapping
    public ResponseEntity<List<RoleOpcion>> obtenerMatriz(@RequestParam Integer idRole, @RequestParam Integer idModulo) {
        return ResponseEntity.ok(roleOpcionService.obtenerMatrizPermisos(idRole, idModulo));
    }

    @PutMapping
    public ResponseEntity<List<RoleOpcion>> guardarMatriz(@RequestParam Integer idRole, @RequestParam Integer idModulo,
                                                            @RequestBody List<RoleOpcion> permisos) {
        return ResponseEntity.ok(roleOpcionService.guardarMatrizPermisos(idRole, idModulo, permisos));
    }
}
