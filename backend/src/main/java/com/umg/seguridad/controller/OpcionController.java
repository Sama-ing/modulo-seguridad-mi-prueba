package com.umg.seguridad.controller;

import com.umg.seguridad.entity.Opcion;
import com.umg.seguridad.service.OpcionService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints del mantenimiento Opcion.
 * TODO: proteger cada endpoint segun el permiso correspondiente
 * (Consultar = GET, Alta = POST, Cambio = PUT, Baja = DELETE) usando
 * @PreAuthorize una vez este listo el esquema de permisos por ROL.
 */
@RestController
@RequestMapping("/api/opciones")
@RequiredArgsConstructor
public class OpcionController {

    private final OpcionService opcionService;

    @GetMapping
    public ResponseEntity<List<Opcion>> findAll() {
        return ResponseEntity.ok(opcionService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Opcion> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(opcionService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Opcion> create(@RequestBody Opcion opcion) {
        return ResponseEntity.ok(opcionService.create(opcion));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Opcion> update(@PathVariable Integer id, @RequestBody Opcion opcion) {
        return ResponseEntity.ok(opcionService.update(id, opcion));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        opcionService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
