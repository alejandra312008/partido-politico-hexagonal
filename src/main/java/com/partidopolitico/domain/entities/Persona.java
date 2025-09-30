package com.partidopolitico.domain.entities;

import com.partidopolitico.domain.valueobjects.Cargo;
import com.partidopolitico.domain.valueobjects.Nombre;

import java.util.Objects;

/**
 * Entidad que representa una persona en el dominio de partidos políticos.
 * Tiene identidad única y puede cambiar de estado.
 */
public class Persona {
    private final PersonaId id;
    private Nombre nombre;
    private Cargo cargo;
    
    public Persona(PersonaId id, Nombre nombre, Cargo cargo) {
        if (id == null) {
            throw new IllegalArgumentException("El ID de la persona no puede ser null");
        }
        if (nombre == null) {
            throw new IllegalArgumentException("El nombre de la persona no puede ser null");
        }
        if (cargo == null) {
            throw new IllegalArgumentException("El cargo de la persona no puede ser null");
        }
        
        this.id = id;
        this.nombre = nombre;
        this.cargo = cargo;
    }
    
    public PersonaId getId() {
        return id;
    }
    
    public Nombre getNombre() {
        return nombre;
    }
    
    public Cargo getCargo() {
        return cargo;
    }
    
    public void cambiarCargo(Cargo nuevoCargo) {
        if (nuevoCargo == null) {
            throw new IllegalArgumentException("El cargo no puede ser null");
        }
        this.cargo = nuevoCargo;
    }
    
    public void cambiarNombre(Nombre nuevoNombre) {
        if (nuevoNombre == null) {
            throw new IllegalArgumentException("El nombre no puede ser null");
        }
        this.nombre = nuevoNombre;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Persona persona = (Persona) o;
        return Objects.equals(id, persona.id);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
    
    @Override
    public String toString() {
        return "Persona{" +
                "id=" + id +
                ", nombre=" + nombre +
                ", cargo=" + cargo +
                '}';
    }
}

