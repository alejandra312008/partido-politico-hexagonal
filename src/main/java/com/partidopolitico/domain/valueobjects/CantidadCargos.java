package com.partidopolitico.domain.valueobjects;

import java.util.Objects;

/**
 * Value Object para representar una cantidad no negativa de cargos.
 */
public class CantidadCargos {
    private final int valor;

    public CantidadCargos(int valor) {
        if (valor < 0) {
            throw new IllegalArgumentException("La cantidad de cargos no puede ser negativa");
        }
        this.valor = valor;
    }

    public int getValor() {
        return valor;
    }

    public CantidadCargos incrementar(int incremento) {
        if (incremento < 0) {
            throw new IllegalArgumentException("El incremento no puede ser negativo");
        }
        long suma = (long) this.valor + incremento;
        if (suma > Integer.MAX_VALUE) {
            throw new IllegalArgumentException("La suma excede el máximo permitido");
        }
        return new CantidadCargos((int) suma);
    }

    public CantidadCargos decrementar(int decremento) {
        if (decremento < 0) {
            throw new IllegalArgumentException("El decremento no puede ser negativo");
        }
        int resultado = this.valor - decremento;
        if (resultado < 0) {
            throw new IllegalArgumentException("El resultado no puede ser negativo");
        }
        return new CantidadCargos(resultado);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        CantidadCargos that = (CantidadCargos) o;
        return valor == that.valor;
    }

    @Override
    public int hashCode() {
        return Objects.hash(valor);
    }

    @Override
    public String toString() {
        return "CantidadCargos{" +
                "valor=" + valor +
                '}';
    }
}



