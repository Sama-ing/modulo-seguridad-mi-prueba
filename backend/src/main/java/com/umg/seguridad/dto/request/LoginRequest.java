package com.umg.seguridad.dto.request;
import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class LoginRequest {

    // @NotBlank: si viene vacio, null, o solo espacios, Spring lo rechaza
    // automaticamente ANTES de que tu codigo se ejecute, devolviendo un
    // 400 Bad Request con el mensaje que pongas aqui.
    // Esto resuelve el Requerimiento #1 del CU-001 (campos obligatorios).
    @NotBlank(message = "El usuario es obligatorio")
    private String idUsuario;

    @NotBlank(message = "El password es obligatorio")
    private String password;
}