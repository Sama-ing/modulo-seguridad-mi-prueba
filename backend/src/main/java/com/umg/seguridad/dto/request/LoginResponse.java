package com.umg.seguridad.dto.request;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class LoginResponse {
    private String token;                    // el JWT
    private UsuarioAutenticadoDTO usuario;   // el perfil
    private List<ModuloDTO> menu;            // el arbol de menu ya armado y filtrado por rol
}