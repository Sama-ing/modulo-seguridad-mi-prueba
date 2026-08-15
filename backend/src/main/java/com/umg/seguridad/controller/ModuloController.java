package com.umg.seguridad.controller;

import com.umg.seguridad.entity.Modulo;
import com.umg.seguridad.service.ModuloService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

/**
 * Endpoints del mantenimiento Modulo.
 * TODO: proteger cada endpoint segun el permiso correspondiente
 * (Consultar = GET, Alta = POST, Cambio = PUT, Baja = DELETE) usando
 * @PreAuthorize una vez este listo el esquema de permisos por ROL.
 */
@RestController
@RequestMapping("/api/modulos")
@RequiredArgsConstructor
public class ModuloController {

    private final ModuloService moduloService;

    @GetMapping
    public ResponseEntity<List<Modulo>> findAll() {
        return ResponseEntity.ok(moduloService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<Modulo> findById(@PathVariable Integer id) {
        return ResponseEntity.ok(moduloService.findById(id));
    }

    @PostMapping
    public ResponseEntity<Modulo> create(@RequestBody Modulo modulo) {
        return ResponseEntity.ok(moduloService.create(modulo));
    }

    @PutMapping("/{id}")
    public ResponseEntity<Modulo> update(@PathVariable Integer id, @RequestBody Modulo modulo) {
        return ResponseEntity.ok(moduloService.update(id, modulo));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Integer id) {
        moduloService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
