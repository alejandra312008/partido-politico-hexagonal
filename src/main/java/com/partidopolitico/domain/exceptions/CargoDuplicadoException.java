package com.partidopolitico.domain.exceptions;

/**
 * Excepción de dominio que se lanza cuando se intenta asignar un cargo duplicado.
 */
public class CargoDuplicadoException extends RuntimeException {
    
    public CargoDuplicadoException(String mensaje) {
        super(mensaje);
    }
    
    public CargoDuplicadoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}

