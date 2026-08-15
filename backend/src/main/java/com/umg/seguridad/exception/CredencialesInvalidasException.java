package com.umg.seguridad.exception;

/** Usuario o password incorrectos (CU-001, Excepciones 3.2 y 3.3). */
public class CredencialesInvalidasException extends RuntimeException {
    public CredencialesInvalidasException(String message) {
        super(message);
    }
}
