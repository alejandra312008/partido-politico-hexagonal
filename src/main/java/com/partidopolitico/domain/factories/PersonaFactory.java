package com.partidopolitico.domain.factories;

import com.partidopolitico.domain.entities.Persona;
import com.partidopolitico.domain.entities.PersonaId;
import com.partidopolitico.domain.valueobjects.Cargo;
import com.partidopolitico.domain.valueobjects.Nombre;

/**
 * Factory para crear instancias de Persona.
 * Encapsula la lógica de creación y validación inicial.
 */
public class PersonaFactory {
    
    /**
     * Crea una nueva persona con los datos básicos.
     */
    public static Persona crearPersona(String nombre, String cargo) {
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre de la persona es requerido");
        }
        if (cargo == null || cargo.trim().isEmpty()) {
            throw new IllegalArgumentException("El cargo de la persona es requerido");
        }
        
        PersonaId id = PersonaId.generar();
        Nombre nombreVO = new Nombre(nombre);
        Cargo cargoVO = new Cargo(cargo);
        
        return new Persona(id, nombreVO, cargoVO);
    }
    
    /**
     * Crea una persona con ID específico (para casos de reconstrucción).
     */
    public static Persona crearPersonaConId(String id, String nombre, String cargo) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la persona es requerido");
        }
        
        PersonaId personaId = new PersonaId(id);
        Nombre nombreVO = new Nombre(nombre);
        Cargo cargoVO = new Cargo(cargo);
        
        return new Persona(personaId, nombreVO, cargoVO);
    }
    
    /**
     * Crea una persona para un cargo específico del partido.
     */
    public static Persona crearPresidente(String nombre) {
        return crearPersona(nombre, "presidente");
    }
    
    public static Persona crearSecretario(String nombre) {
        return crearPersona(nombre, "secretario");
    }
    
    public static Persona crearTesorero(String nombre) {
        return crearPersona(nombre, "tesorero");
    }
}




