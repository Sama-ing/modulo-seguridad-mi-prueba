package com.umg.seguridad.dto.request;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class ErrorResponse {
    private LocalDateTime timestamp;
    private int status;      // codigo HTTP, ej. 401
    private String codigo;   // codigo interno, ej. "USUARIO_BLOQUEADO"
    private String mensaje;  // texto legible para mostrar al usuario
}