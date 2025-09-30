package com.partidopolitico.domain.exceptions;

/**
 * Excepción de dominio que se lanza cuando se intenta actualizar
 * las estadísticas de un partido con valores inválidos.
 */
public class EstadisticaInvalidaException extends RuntimeException {
    
    public EstadisticaInvalidaException(String mensaje) {
        super(mensaje);
    }
    
    public EstadisticaInvalidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}




