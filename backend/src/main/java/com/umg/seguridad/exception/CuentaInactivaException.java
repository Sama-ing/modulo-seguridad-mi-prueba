package com.umg.seguridad.exception;

/** Se lanza cuando un usuario intenta iniciar sesion y su estado es Inactivo. */
public class CuentaInactivaException extends RuntimeException {
    public CuentaInactivaException(String message) {
        super(message);
    }
}
