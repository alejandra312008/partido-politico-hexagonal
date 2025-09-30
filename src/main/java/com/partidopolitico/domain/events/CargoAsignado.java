package com.partidopolitico.domain.events;

import com.partidopolitico.domain.entities.PartidoId;
import com.partidopolitico.domain.entities.PersonaId;

import java.time.LocalDateTime;

/**
 * Evento de dominio que se dispara cuando se asigna un cargo a una persona.
 */
public class CargoAsignado {
    private final PartidoId partidoId;
    private final PersonaId personaId;
    private final String cargo;
    private final LocalDateTime ocurridoEn;
    
    public CargoAsignado(PartidoId partidoId, PersonaId personaId, String cargo) {
        this.partidoId = partidoId;
        this.personaId = personaId;
        this.cargo = cargo;
        this.ocurridoEn = LocalDateTime.now();
    }
    
    public PartidoId getPartidoId() {
        return partidoId;
    }
    
    public PersonaId getPersonaId() {
        return personaId;
    }
    
    public String getCargo() {
        return cargo;
    }
    
    public LocalDateTime getOcurridoEn() {
        return ocurridoEn;
    }
    
    @Override
    public String toString() {
        return "CargoAsignado{" +
                "partidoId=" + partidoId +
                ", personaId=" + personaId +
                ", cargo='" + cargo + '\'' +
                ", ocurridoEn=" + ocurridoEn +
                '}';
    }
}

