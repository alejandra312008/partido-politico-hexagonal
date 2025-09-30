package com.partidopolitico.domain.entities;

import java.util.Objects;
import java.util.UUID;

/**
 * Identificador único para un partido político.
 */
public class PartidoId {
    private final String valor;
    
    public PartidoId(String valor) {
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del partido no puede ser null o vacío");
        }
        this.valor = valor.trim();
    }
    
    public static PartidoId generar() {
        return new PartidoId(UUID.randomUUID().toString());
    }
    
    public String getValor() {
        return valor;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        PartidoId partidoId = (PartidoId) o;
        return Objects.equals(valor, partidoId.valor);
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }
    
    @Override
    public String toString() {
        return "PartidoId{" +
                "valor='" + valor + '\'' +
                '}';
    }
}

