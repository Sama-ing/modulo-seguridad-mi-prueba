package com.umg.seguridad.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity                              // Le dice a Hibernate: esta clase = una tabla
@Table(name = "empresa")             // Nombre exacto de la tabla en Postgres (minusculas)
@Data                                 // Lombok: genera getters/setters/toString/equals/hashCode
@NoArgsConstructor                    // Constructor vacio - obligatorio para JPA (ver explicacion mas abajo)
@AllArgsConstructor                   // Constructor con todos los campos - util para pruebas/mapeos manuales
public class Empresa {

    @Id                                                    // Llave primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY)    // El ID lo genera Postgres (columna SERIAL), no Java
    @Column(name = "idempresa")
    private Integer idEmpresa;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "direccion", nullable = false, length = 200)
    private String direccion;

    @Column(name = "nit", nullable = false, length = 20)
    private String nit;

    // --- Politicas de password de esta empresa (tabla EMPRESA en el script) ---
    // Estos 8 campos los usa AuthService para validar intentos de login,
    // y los va a usar Jonathan para validar password nuevo al crearlo/cambiarlo.

    @Column(name = "passwordcantidadmayusculas")
    private Integer passwordCantidadMayusculas;

    @Column(name = "passwordcantidadminusculas")
    private Integer passwordCantidadMinusculas;

    @Column(name = "passwordcantidadcaracteresespeciales")
    private Integer passwordCantidadCaracteresEspeciales;

    @Column(name = "passwordcantidadcaducidaddias")
    private Integer passwordCantidadCaducidadDias;

    @Column(name = "passwordlargo")
    private Integer passwordLargo;

    // ESTE es el campo clave para el bloqueo de cuenta (Requerimiento #3 del CU-001)
    @Column(name = "passwordintentosantesdebloquear")
    private Integer passwordIntentosAntesDeBloquear;

    @Column(name = "passwordcantidadnumeros")
    private Integer passwordCantidadNumeros;

    @Column(name = "passwordcantidadpreguntasvalidar")
    private Integer passwordCantidadPreguntasValidar;

    // --- Campos de auditoria, presentes en TODAS las tablas del sistema ---
    @Column(name = "fechacreacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "usuariocreacion", nullable = false, length = 100)
    private String usuarioCreacion;

    @Column(name = "fechamodificacion")
    private LocalDateTime fechaModificacion;

    @Column(name = "usuariomodificacion", length = 100)
    private String usuarioModificacion;
}