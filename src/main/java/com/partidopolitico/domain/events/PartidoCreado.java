package com.partidopolitico.domain.events;

import com.partidopolitico.domain.entities.PartidoId;
import com.partidopolitico.domain.valueobjects.Nombre;
import com.partidopolitico.domain.valueobjects.Eslogan;
import com.partidopolitico.domain.valueobjects.Pais;

import java.time.LocalDateTime;

/**
 * Evento de dominio que se dispara cuando se crea un nuevo partido político.
 */
public class PartidoCreado {
    private final PartidoId partidoId;
    private final Nombre nombre;
    private final Eslogan eslogan;
    private final Pais pais;
    private final LocalDateTime ocurridoEn;
    
    public PartidoCreado(PartidoId partidoId, Nombre nombre, Eslogan eslogan, Pais pais) {
        this.partidoId = partidoId;
        this.nombre = nombre;
        this.eslogan = eslogan;
        this.pais = pais;
        this.ocurridoEn = LocalDateTime.now();
    }
    
    public PartidoId getPartidoId() {
        return partidoId;
    }
    
    public Nombre getNombre() {
        return nombre;
    }
    
    public Eslogan getEslogan() {
        return eslogan;
    }
    
    public Pais getPais() {
        return pais;
    }
    
    public LocalDateTime getOcurridoEn() {
        return ocurridoEn;
    }
    
    @Override
    public String toString() {
        return "PartidoCreado{" +
                "partidoId=" + partidoId +
                ", nombre=" + nombre +
                ", eslogan=" + eslogan +
                ", pais=" + pais +
                ", ocurridoEn=" + ocurridoEn +
                '}';
    }
}

