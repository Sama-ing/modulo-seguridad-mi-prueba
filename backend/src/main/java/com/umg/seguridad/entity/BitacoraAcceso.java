package com.umg.seguridad.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "bitacora_acceso")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class BitacoraAcceso {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "idbitacoraacceso")
    private Integer idBitacoraAcceso;

    // OJO: es un String normal, NO una relacion @ManyToOne a Usuario.
    // Es a proposito: la tabla no tiene FOREIGN KEY hacia USUARIO, porque
    // necesitamos poder registrar intentos con un usuario que NO EXISTE
    // (uno de los 5 tipos de TIPO_ACCESO es justo "Usuario no existe").
    @Column(name = "idusuario", nullable = false, length = 100)
    private String idUsuario;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idtipoacceso", nullable = false)
    private TipoAcceso tipoAcceso;

    @Column(name = "fechaacceso", nullable = false)
    private LocalDateTime fechaAcceso;

    @Column(name = "httpuseragent", length = 200)
    private String httpUserAgent;

    @Column(name = "direccionip", length = 50)
    private String direccionIp;

    @Column(name = "acceso", length = 100)
    private String acceso;

    @Column(name = "sistemaoperativo", length = 50)
    private String sistemaOperativo;

    @Column(name = "dispositivo", length = 50)
    private String dispositivo;

    @Column(name = "browser", length = 50)
    private String browser;

    @Column(name = "sesion", length = 100)
    private String sesion;
}