package com.partidopolitico.domain.services;

import com.partidopolitico.domain.aggregates.PartidoPolitico;
import com.partidopolitico.domain.valueobjects.Estadisticas;

/**
 * Servicio de dominio que calcula estadísticas de un partido político.
 * Encapsula reglas de negocio que involucran múltiples entidades.
 */
public class CalculadoraEstadisticas {
    
    /**
     * Calcula el total de cargos ocupados por un partido.
     */
    public int calcularTotalCargos(PartidoPolitico partido) {
        if (partido == null) {
            throw new IllegalArgumentException("El partido no puede ser null");
        }
        
        return partido.getEstadisticas().getTotalCargos();
    }
    
    /**
     * Verifica si un partido tiene una estructura completa de liderazgo.
     */
    public boolean tieneEstructuraCompleta(PartidoPolitico partido) {
        if (partido == null) {
            throw new IllegalArgumentException("El partido no puede ser null");
        }
        
        return partido.tieneEstructuraCompleta();
    }
    
    /**
     * Calcula el porcentaje de éxito del partido basado en sus estadísticas.
     */
    public double calcularPorcentajeExito(PartidoPolitico partido) {
        if (partido == null) {
            throw new IllegalArgumentException("El partido no puede ser null");
        }
        
        Estadisticas stats = partido.getEstadisticas();
        int totalCargos = stats.getTotalCargos();
        
        if (totalCargos == 0) {
            return 0.0;
        }
        
        // Fórmula de éxito: presidentes tienen mayor peso
        double puntuacion = (stats.getNumPresidentes() * 10.0) +
                          (stats.getNumGobernadores() * 5.0) +
                          (stats.getNumAlcaldes() * 3.0) +
                          (stats.getNumConcejales() * 1.0) +
                          (stats.getNumCongresistas() * 2.0);
        
        return Math.min(puntuacion / 100.0, 1.0); // Máximo 100%
    }
    
    /**
     * Verifica si un partido es exitoso basado en sus estadísticas.
     */
    public boolean esPartidoExitoso(PartidoPolitico partido) {
        return calcularPorcentajeExito(partido) >= 0.5; // 50% o más
    }
}




