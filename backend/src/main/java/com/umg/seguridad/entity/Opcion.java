package com.umg.seguridad.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "opcion")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Opcion {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idopcion")
    private Integer idOpcion;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idmenu", nullable = false)
    private Menu menu;

    @Column(name = "nombre", nullable = false, length = 50)
    private String nombre;

    @Column(name = "ordenmenu", nullable = false)
    private Integer ordenMenu;

    // Ruta de Angular a la que navega esta opcion al hacer clic
    // (ej. "usuario", "empresa"). Antes en el script original decia
    // "empresa.php" porque asumia backend PHP; lo cambiamos porque
    // el frontend real es una SPA Angular.
    @Column(name = "pagina", nullable = false, length = 100)
    private String pagina;

    @Column(name = "fechacreacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "usuariocreacion", nullable = false, length = 100)
    private String usuarioCreacion;

    @Column(name = "fechamodificacion")
    private LocalDateTime fechaModificacion;

    @Column(name = "usuariomodificacion", length = 100)
    private String usuarioModificacion;
}