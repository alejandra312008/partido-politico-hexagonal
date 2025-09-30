package com.partidopolitico.domain.valueobjects;

import java.util.Objects;

/**
 * Value Object que representa el cargo de una persona en el partido.
 */
public class Cargo {
    private final String valor;
    
    public Cargo(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El cargo no puede ser null");
        }
        String limpio = valor.trim().toLowerCase();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El cargo no puede estar vacío");
        }
        this.valor = limpio;
    }
    
    public String getValor() {
        return valor;
    }
    
    public boolean esPresidente() {
        return "presidente".equals(valor);
    }
    
    public boolean esSecretario() {
        return "secretario".equals(valor);
    }
    
    public boolean esTesorero() {
        return "tesorero".equals(valor);
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Cargo cargo = (Cargo) o;
        return Objects.equals(valor, cargo.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "Cargo{" +
                "valor='" + valor + '\'' +
                '}';
    }
}