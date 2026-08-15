package com.umg.seguridad.entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "usuario")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {

    // OJO: aqui NO hay @GeneratedValue. El "IdUsuario" es el nombre de
    // usuario que la persona elige (ej. "Administrador"), no un numero
    // que la base de datos inventa sola.
    @Id
    @Column(name = "idusuario", length = 100)
    private String idUsuario;

    @Column(name = "nombre", nullable = false, length = 100)
    private String nombre;

    @Column(name = "apellido", nullable = false, length = 100)
    private String apellido;

    @Column(name = "fechanacimiento", nullable = false)
    private LocalDate fechaNacimiento;

    // Relacion 1: en que estado esta la cuenta (Activo/Bloqueado/Inactivo)
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idstatususuario", nullable = false)
    private StatusUsuario statusUsuario;

    // Guarda el HASH del password (BCrypt), nunca el password en texto plano.
    // Ver PasswordSecurityService para como se valida/genera este hash.
    @Column(name = "password", nullable = false, length = 100)
    private String password;

    // Relacion 2
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idgenero", nullable = false)
    private Genero genero;

    @Column(name = "ultimafechaingreso")
    private LocalDateTime ultimaFechaIngreso;

    // Contador de intentos fallidos consecutivos. AuthService lo incrementa
    // en cada password incorrecto y lo resetea a 0 en login exitoso.
    @Column(name = "intentosdeacceso")
    private Integer intentosDeAcceso;

    // Identificador de la sesion activa (se genera un UUID nuevo en cada login)
    @Column(name = "sesionactual", length = 100)
    private String sesionActual;

    @Column(name = "ultimafechacambiopassword")
    private LocalDateTime ultimaFechaCambioPassword;

    @Column(name = "correoelectronico", length = 100)
    private String correoElectronico;

    // 0 = no requiere, 1 = si requiere cambiar password al entrar
    // (por ejemplo si el admin fuerza el cambio, o por caducidad)
    @Column(name = "requierecambiarpassword")
    private Integer requiereCambiarPassword;

    // IMPORTANTE: @Lob solo, en Postgres + Hibernate 6, mapea byte[] a
    // OID (un "puntero" a un objeto grande separado) en vez de BYTEA
    // (el tipo binario simple que realmente tiene la columna). Con
    // @JdbcTypeCode(SqlTypes.VARBINARY) forzamos el mapeo correcto a BYTEA.
    @JdbcTypeCode(SqlTypes.VARBINARY)
    @Column(name = "fotografia")
    private byte[] fotografia;

    @Column(name = "telefonomovil", length = 30)
    private String telefonoMovil;

    // Relacion 3: de aqui se llega a la Empresa (sucursal.getEmpresa())
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idsucursal", nullable = false)
    private Sucursal sucursal;

    @Column(name = "pregunta", nullable = false, length = 200)
    private String pregunta;

    @Column(name = "respuesta", nullable = false, length = 200)
    private String respuesta;

    // Relacion 4: el rol determina que menu/permisos construye MenuService
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "idrole", nullable = false)
    private Role role;

    @Column(name = "fechacreacion", nullable = false)
    private LocalDateTime fechaCreacion;

    @Column(name = "usuariocreacion", nullable = false, length = 100)
    private String usuarioCreacion;

    @Column(name = "fechamodificacion")
    private LocalDateTime fechaModificacion;

    @Column(name = "usuariomodificacion", length = 100)
    private String usuarioModificacion;
}