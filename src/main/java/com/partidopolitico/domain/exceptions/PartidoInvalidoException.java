package com.partidopolitico.domain.exceptions;

/**
 * Excepción de dominio que se lanza cuando se detecta un estado inválido del partido.
 */
public class PartidoInvalidoException extends RuntimeException {
    
    public PartidoInvalidoException(String mensaje) {
        super(mensaje);
    }
    
    public PartidoInvalidoException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}