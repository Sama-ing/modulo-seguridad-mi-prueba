package com.umg.seguridad.controller;

import com.umg.seguridad.entity.StatusUsuario;
import com.umg.seguridad.service.StatusUsuarioService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints del mantenimiento StatusUsuario.
 * TODO: proteger cada endpoint segun el permiso correspondiente
 * (Consultar = GET, Alta = POST, Cambio = PUT, Baja = DELETE) usando
 * @PreAuthorize una vez este listo el esquema de permisos por ROL.
 */
@RestController
@RequestMapping("/api/estatus-usuario")
@RequiredArgsConstructor
public class StatusUsuarioController {

    private final StatusUsuarioService statusUsuarioService;

    @GetMapping
    public ResponseEntity<List<StatusUsuario>> findAll() {
        return ResponseEntity.ok(statusUsuarioService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<StatusUsuario> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(statusUsuarioService.findById(id));
    }

    @PostMapping
    public ResponseEntity<StatusUsuario> create(@RequestBody StatusUsuario statusUsuario) {
        return ResponseEntity.ok(statusUsuarioService.create(statusUsuario));
    }

    @PutMapping("/{id}")
    public ResponseEntity<StatusUsuario> update(@PathVariable Integer id, @RequestBody StatusUsuario statusUsuario) {
        return ResponseEntity.ok(statusUsuarioService.update(id, statusUsuario));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        statusUsuarioService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
