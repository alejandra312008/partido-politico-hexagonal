package com.partidopolitico.domain.valueobjects;

import java.util.Objects;

/**
 * Value Object que representa el eslogan de un partido político.
 * Es inmutable y encapsula las reglas de validación.
 */
public class Eslogan {
    private final String valor;
    
    public Eslogan(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El eslogan no puede ser null");
        }
        if (valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El eslogan no puede estar vacío");
        }
        if (valor.trim().length() < 5) {
            throw new IllegalArgumentException("El eslogan debe tener al menos 5 caracteres");
        }
        if (valor.trim().length() > 200) {
            throw new IllegalArgumentException("El eslogan no puede exceder 200 caracteres");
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
        Eslogan eslogan = (Eslogan) o;
        return Objects.equals(valor, eslogan.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "Eslogan{" +
                "valor='" + valor + '\'' +
                '}';
    }
}

