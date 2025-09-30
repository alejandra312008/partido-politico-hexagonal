package com.partidopolitico.domain.entities;

import java.util.Objects;
import java.util.UUID;

/**
 * Identificador único para una persona.
 */
public class PersonaId {
    private final String valor;
    
    public PersonaId(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID de la persona no puede ser null o vacío");
        }
        this.valor = valor.trim();
    }
    
    public static PersonaId generar() {
        return new PersonaId(UUID.randomUUID().toString());
    }
    
    public String getValor() {
        return valor;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PersonaId personaId = (PersonaId) o;
        return Objects.equals(valor, personaId.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "PersonaId{" +
                "valor='" + valor + '\'' +
                '}';
    }
}

