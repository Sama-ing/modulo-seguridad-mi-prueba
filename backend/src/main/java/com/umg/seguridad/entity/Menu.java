package com.umg.seguridad.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "menu")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Menu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idmenu")
    private Integer idMenu;

    // Cada Menu pertenece a UN Modulo (muchos-a-uno, igual que Sucursal->Empresa)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idmodulo", nullable = false)
    private Modulo modulo;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "ordenmenu", nullable = false)
    private Integer ordenMenu;

    @Column(name = "fechacreacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "usuariocreacion", nullable = false, length = 100)
    private String usuarioCreacion;

    @Column(name = "fechamodificacion")
    private LocalDateTime fechaModificacion;

    @Column(name = "usuariomodificacion", length = 100)
    private String usuarioModificacion;
}