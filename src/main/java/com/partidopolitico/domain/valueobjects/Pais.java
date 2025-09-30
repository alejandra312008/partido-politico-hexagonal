package com.partidopolitico.domain.valueobjects;

import java.util.Objects;

/**
 * Value Object que representa el país de un partido político.
 * Es inmutable y encapsula las reglas de validación.
 */
public class Pais {
    private final String valor;
    
    public Pais(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El país no puede ser null");
        }
        if (valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El país no puede estar vacío");
        }
        if (valor.trim().length() < 2) {
            throw new IllegalArgumentException("El país debe tener al menos 2 caracteres");
        }
        if (valor.trim().length() > 50) {
            throw new IllegalArgumentException("El país no puede exceder 50 caracteres");
        }
        this.valor = valor.trim();
    }
    
    public String getValor() {
        return valor;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Pais pais = (Pais) o;
        return Objects.equals(valor, pais.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "Pais{" +
                "valor='" + valor + '\'' +
                '}';
    }
}

