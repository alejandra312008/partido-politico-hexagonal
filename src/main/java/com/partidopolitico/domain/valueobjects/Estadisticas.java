package com.partidopolitico.domain.valueobjects;

import java.util.Objects;

/**
 * Value Object que representa las estadísticas de cargos del partido.
 */
public class Estadisticas {
    private final int numPresidentes;
    private final int numGobernadores;
    private final int numAlcaldes;
    private final int numConcejales;
    private final int numCongresistas;
    
    public Estadisticas(int numPresidentes, int numGobernadores, int numAlcaldes, 
                       int numConcejales, int numCongresistas) {
        if (numPresidentes < 0) {
            throw new IllegalArgumentException("El número de presidentes no puede ser negativo");
        }
        if (numGobernadores < 0) {
            throw new IllegalArgumentException("El número de gobernadores no puede ser negativo");
        }
        if (numAlcaldes < 0) {
            throw new IllegalArgumentException("El número de alcaldes no puede ser negativo");
        }
        if (numConcejales < 0) {
            throw new IllegalArgumentException("El número de concejales no puede ser negativo");
        }
        if (numCongresistas < 0) {
            throw new IllegalArgumentException("El número de congresistas no puede ser negativo");
        }
        
        this.numPresidentes = numPresidentes;
        this.numGobernadores = numGobernadores;
        this.numAlcaldes = numAlcaldes;
        this.numConcejales = numConcejales;
        this.numCongresistas = numCongresistas;
    }
    
    public int getNumPresidentes() {
        return numPresidentes;
    }
    
    public int getNumGobernadores() {
        return numGobernadores;
    }
    
    public int getNumAlcaldes() {
        return numAlcaldes;
    }
    
    public int getNumConcejales() {
        return numConcejales;
    }
    
    public int getNumCongresistas() {
        return numCongresistas;
    }
    
    public boolean tieneCargos() {
        return numPresidentes > 0 || numGobernadores > 0 || numAlcaldes > 0 || 
               numConcejales > 0 || numCongresistas > 0;
    }
    
    public int getTotalCargos() {
        return numPresidentes + numGobernadores + numAlcaldes + numConcejales + numCongresistas;
    }
    
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Estadisticas that = (Estadisticas) o;
        return numPresidentes == that.numPresidentes &&
               numGobernadores == that.numGobernadores &&
               numAlcaldes == that.numAlcaldes &&
               numConcejales == that.numConcejales &&
               numCongresistas == that.numCongresistas;
    }
    
    @Override
    public int hashCode() {
        return Objects.hash(numPresidentes, numGobernadores, numAlcaldes, numConcejales, numCongresistas);
    }
    
    @Override
    public String toString() {
        return "Estadisticas{" +
                "numPresidentes=" + numPresidentes +
                ", numGobernadores=" + numGobernadores +
                ", numAlcaldes=" + numAlcaldes +
                ", numConcejales=" + numConcejales +
                ", numCongresistas=" + numCongresistas +
                '}';
    }
}