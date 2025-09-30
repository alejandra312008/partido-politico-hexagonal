package com.partidopolitico.domain.services;

import com.partidopolitico.domain.aggregates.PartidoPolitico;
import com.partidopolitico.domain.entities.Persona;
import com.partidopolitico.domain.exceptions.PartidoInvalidoException;
import com.partidopolitico.domain.valueobjects.Cargo;

/**
 * Servicio de dominio que valida reglas de negocio de un partido político.
 * Encapsula validaciones complejas que involucran múltiples entidades.
 */
public class ValidadorPartido {
    
    /**
     * Valida que un partido tenga una estructura de liderazgo válida.
     */
    public void validarEstructuraLiderazgo(PartidoPolitico partido) {
        if (partido == null) {
            throw new IllegalArgumentException("El partido no puede ser null");
        }
        
        if (!partido.tieneEstructuraCompleta()) {
            throw new PartidoInvalidoException("El partido debe tener presidente, secretario y tesorero asignados");
        }
    }
    
    /**
     * Valida que una persona pueda ser asignada a un cargo específico.
     */
    public void validarAsignacionCargo(Persona persona, Cargo cargo) {
        if (persona == null) {
            throw new IllegalArgumentException("La persona no puede ser null");
        }
        if (cargo == null) {
            throw new IllegalArgumentException("El cargo no puede ser null");
        }
        
        // Validar que la persona tenga el cargo correcto
        if (!persona.getCargo().equals(cargo)) {
            throw new PartidoInvalidoException("La persona no tiene el cargo requerido: " + cargo.getValor());
        }
    }
    
    /**
     * Valida que un partido tenga estadísticas consistentes.
     */
    public void validarEstadisticas(PartidoPolitico partido) {
        if (partido == null) {
            throw new IllegalArgumentException("El partido no puede ser null");
        }
        
        if (!partido.tieneCargosAsignados()) {
            throw new PartidoInvalidoException("El partido debe tener al menos un cargo asignado");
        }
    }
    
    /**
     * Valida que un partido esté completo y listo para operar.
     */
    public boolean esPartidoCompleto(PartidoPolitico partido) {
        if (partido == null) {
            return false;
        }
        
        return partido.tieneEstructuraCompleta() && 
               partido.tieneCargosAsignados();
    }
}




