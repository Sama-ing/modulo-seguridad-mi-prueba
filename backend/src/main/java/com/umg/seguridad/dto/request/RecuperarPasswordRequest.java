package com.umg.seguridad.dto.request;

import jakarta.validation.constraints.NotBlank;

/** Recuperacion via pregunta de seguridad; agregar variante por correo/token segun se implemente. */
public record RecuperarPasswordRequest(
        @NotBlank String usuario,
        @NotBlank String respuestaRecuperacion,
        @NotBlank String passwordNuevo
) {
}
