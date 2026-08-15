package com.umg.seguridad.exception;

/** Se lanza cuando un usuario intenta iniciar sesion y su estado es Bloqueado. */
public class CuentaBloqueadaException extends RuntimeException {
    public CuentaBloqueadaException(String message) {
        super(message);
    }
}
