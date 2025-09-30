package com.partidopolitico.domain.events;

import com.partidopolitico.domain.entities.PartidoId;
import com.partidopolitico.domain.valueobjects.Estadisticas;

import java.time.LocalDateTime;

/**
 * Evento de dominio que se dispara cuando se actualizan las estadísticas del partido.
 */
public class EstadisticaActualizada {
    private final PartidoId partidoId;
    private final Estadisticas estadisticas;
    private final LocalDateTime ocurridoEn;
    
    public EstadisticaActualizada(PartidoId partidoId, Estadisticas estadisticas) {
        this.partidoId = partidoId;
        this.estadisticas = estadisticas;
        this.ocurridoEn = LocalDateTime.now();
    }
    
    public PartidoId getPartidoId() {
        return partidoId;
    }
    
    public Estadisticas getEstadisticas() {
        return estadisticas;
    }
    
    public LocalDateTime getOcurridoEn() {
        return ocurridoEn;
    }
    
    @Override
    public String toString() {
        return "EstadisticaActualizada{" +
                "partidoId=" + partidoId +
                ", estadisticas=" + estadisticas +
                ", ocurridoEn=" + ocurridoEn +
                '}';
    }
}

