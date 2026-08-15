package com.umg.seguridad.dto.request;



import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UsuarioAutenticadoDTO {
    private String idUsuario;
    private String nombre;
    private String apellido;
    private String correoElectronico;
    private String rol;                        // el NOMBRE del rol, no el objeto Role completo
    private boolean requiereCambiarPassword;    // para que el frontend redirija a cambio de password
}