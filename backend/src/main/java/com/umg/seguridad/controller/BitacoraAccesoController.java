package com.umg.seguridad.controller;

import com.umg.seguridad.entity.BitacoraAcceso;
import com.umg.seguridad.repository.BitacoraAccesoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

/** Consulta de bitacora de acceso (pruebas 1 y 5 del CU-001). Solo lectura. */
@RestController
@RequestMapping("/api/bitacora")
@RequiredArgsConstructor
public class BitacoraAccesoController {

    private final BitacoraAccesoRepository bitacoraAccesoRepository;

    @GetMapping
    public ResponseEntity<List<BitacoraAcceso>> findAll() {
        return ResponseEntity.ok(bitacoraAccesoRepository.findAll());
    }

    // idUsuario es String (el username), no Long -- coincide con la
    // llave primaria real de USUARIO.
    @GetMapping("/usuario/{idUsuario}")
    public ResponseEntity<List<BitacoraAcceso>> findByUsuario(@PathVariable String idUsuario) {
        return ResponseEntity.ok(bitacoraAccesoRepository.findByIdUsuarioOrderByFechaAccesoDesc(idUsuario));
    }
}
