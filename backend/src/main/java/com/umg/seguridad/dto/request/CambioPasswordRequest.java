package com.umg.seguridad.dto.request;

import jakarta.validation.constraints.NotBlank;

public record CambioPasswordRequest(
        @NotBlank String passwordActual,
        @NotBlank String passwordNuevo
) {
}
