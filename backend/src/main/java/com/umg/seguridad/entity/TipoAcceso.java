package com.umg.seguridad.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "tipo_acceso")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class TipoAcceso {

    // Igual que StatusUsuario: numeros segun el orden del INSERT en el
    // script semilla. Revisa el script si tienes duda del orden real.
public static final int ACCESO_CONCEDIDO = 1;
public static final int BLOQUEADO_PASSWORD_INCORRECTO = 2;
public static final int BLOQUEADO_INTENTOS_EXCEDIDOS = 3;
public static final int USUARIO_INACTIVO = 4;
public static final int USUARIO_NO_EXISTE = 5;
public static final int CIERRE_SESION = 6;
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idtipoacceso")
    private Integer idTipoAcceso;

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