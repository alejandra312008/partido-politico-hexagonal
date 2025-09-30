package com.partidopolitico.domain.valueobjects;

import java.util.Objects;

/**
 * Value Object que representa el nombre de una persona.
 */
public class Nombre {
    private final String valor;
    
    public Nombre(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El nombre no puede ser null");
        }
        String limpio = valor.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede estar vacío");
        }
        if (limpio.length() < 2) {
            throw new IllegalArgumentException("El nombre debe tener al menos 2 caracteres");
        }
        if (limpio.length() > 100) {
            throw new IllegalArgumentException("El nombre no puede exceder 100 caracteres");
        }
        this.valor = limpio;
    }
    
    public String getValor() {
        return valor;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Nombre nombre = (Nombre) o;
        return Objects.equals(valor, nombre.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "Nombre{" +
                "valor='" + valor + '\'' +
                '}';
    }
}