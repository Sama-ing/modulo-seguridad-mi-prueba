package com.umg.seguridad.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "role_opcion")
@IdClass(RoleOpcionId.class)   // Conecta esta entidad con su clase de llave compuesta
@Data
@NoArgsConstructor
@AllArgsConstructor
public class RoleOpcion {

    // Los DOS @Id juntos forman la llave primaria compuesta
    // (equivale a PRIMARY KEY (IdRole, IdOpcion) en el SQL).
    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idrole")
    private Role role;

    @Id
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idopcion")
    private Opcion opcion;

    // Los 5 permisos RBAC del documento (Consultar se implica con solo
    // que exista esta fila; estos 5 son las acciones extra)
    @Column(name = "alta", nullable = false)
    private Boolean alta;       // crear

    @Column(name = "baja", nullable = false)
    private Boolean baja;       // eliminar

    @Column(name = "cambio", nullable = false)
    private Boolean cambio;     // editar

    @Column(name = "imprimir", nullable = false)
    private Boolean imprimir;

    @Column(name = "exportar", nullable = false)
    private Boolean exportar;

    @Column(name = "fechacreacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "usuariocreacion", nullable = false, length = 100)
    private String usuarioCreacion;

    @Column(name = "fechamodificacion")
    private LocalDateTime fechaModificacion;

    @Column(name = "usuariomodificacion", length = 100)
    private String usuarioModificacion;
}