package com.partidopolitico.domain.valueobjects;

import java.util.Objects;

/**
 * Value Object que representa el nombre de un partido político.
 * Es inmutable y valida que el nombre sea no vacío y de longitud razonable.
 */
public class NombrePartido {
    private final String valor;

    public NombrePartido(String valor) {
        if (valor == null) {
            throw new IllegalArgumentException("El nombre del partido no puede ser null");
        }
        String limpio = valor.trim();
        if (limpio.isEmpty()) {
            throw new IllegalArgumentException("El nombre del partido no puede estar vacío");
        }
        if (limpio.length() < 3) {
            throw new IllegalArgumentException("El nombre del partido debe tener al menos 3 caracteres");
        }
        if (limpio.length() > 100) {
            throw new IllegalArgumentException("El nombre del partido no puede exceder 100 caracteres");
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
        NombrePartido that = (NombrePartido) o;
        return Objects.equals(valor, that.valor);
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return "NombrePartido{" +
                "valor='" + valor + '\'' +
                '}';
    }
}



