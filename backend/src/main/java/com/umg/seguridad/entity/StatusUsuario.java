package com.umg.seguridad.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "status_usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatusUsuario {

    // Constantes en vez de "numeros magicos": asi el codigo de negocio
    // se lee "if (status == StatusUsuario.BLOQUEADO)" en vez de "== 2".
    // Los valores 1, 2, 3 corresponden al ORDEN en que el script semilla
    // inserta las filas (revisa el INSERT INTO STATUS_USUARIO del script).
    public static final int ACTIVO = 1;
    public static final int BLOQUEADO = 2;
    public static final int INACTIVO = 3;

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idstatususuario")
    private Integer idStatusUsuario;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "fechacreacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "usuariocreacion", nullable = false, length = 100)
    private String usuarioCreacion;

    @Column(name = "fechamodificacion")
    private LocalDateTime fechaModificacion;

    @Column(name = "usuariomodificacion", length = 100)
    private String usuarioModificacion;
}