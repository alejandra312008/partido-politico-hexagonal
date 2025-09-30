package com.partidopolitico.domain.aggregates;

import com.partidopolitico.domain.entities.PartidoId;
import com.partidopolitico.domain.entities.Persona;
import com.partidopolitico.domain.entities.PersonaId;
import com.partidopolitico.domain.valueobjects.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para el Agregado PartidoPolitico.
 */
class PartidoPoliticoTest {
    
    private PartidoId partidoId;
    private Nombre nombre;
    private Eslogan eslogan;
    private Pais pais;
    private PartidoPolitico partido;
    
    @BeforeEach
    void setUp() {
        partidoId = PartidoId.generar();
        nombre = new Nombre("Partido Verde");
        eslogan = new Eslogan("Por un futuro sostenible");
        pais = new Pais("Colombia");
        partido = new PartidoPolitico(partidoId, nombre, eslogan, pais);
    }
    
    @Test
    void deberiaCrearPartidoCorrectamente() {
        // Then
        assertEquals(partidoId, partido.getId());
        assertEquals(nombre, partido.getNombre());
        assertEquals(eslogan, partido.getEslogan());
        assertEquals(pais, partido.getPais());
        assertNotNull(partido.getEventosDominio());
        assertEquals(1, partido.getEventosDominio().size());
    }
    
    @Test
    void deberiaAsignarPresidente() {
        // Given
        PersonaId personaId = PersonaId.generar();
        Persona presidente = new Persona(personaId, new Nombre("Juan Pérez"), new Cargo("presidente"));
        
        // When
        partido.asignarPresidente(presidente);
        
        // Then
        assertEquals(presidente, partido.getPresidente());
        assertEquals(2, partido.getEventosDominio().size());
    }
    
    @Test
    void deberiaAsignarSecretario() {
        // Given
        PersonaId personaId = PersonaId.generar();
        Persona secretario = new Persona(personaId, new Nombre("María García"), new Cargo("secretario"));
        
        // When
        partido.asignarSecretario(secretario);
        
        // Then
        assertEquals(secretario, partido.getSecretario());
        assertEquals(2, partido.getEventosDominio().size());
    }
    
    @Test
    void deberiaAsignarTesorero() {
        // Given
        PersonaId personaId = PersonaId.generar();
        Persona tesorero = new Persona(personaId, new Nombre("Carlos López"), new Cargo("tesorero"));
        
        // When
        partido.asignarTesorero(tesorero);
        
        // Then
        assertEquals(tesorero, partido.getTesorero());
        assertEquals(2, partido.getEventosDominio().size());
    }
    
    @Test
    void deberiaTenerEstructuraCompletaCuandoTodosLosCargosEstanAsignados() {
        // Given
        Persona presidente = new Persona(PersonaId.generar(), new Nombre("Juan"), new Cargo("presidente"));
        Persona secretario = new Persona(PersonaId.generar(), new Nombre("María"), new Cargo("secretario"));
        Persona tesorero = new Persona(PersonaId.generar(), new Nombre("Carlos"), new Cargo("tesorero"));
        
        // When
        partido.asignarPresidente(presidente);
        partido.asignarSecretario(secretario);
        partido.asignarTesorero(tesorero);
        
        // Then
        assertTrue(partido.tieneEstructuraCompleta());
    }
    
    @Test
    void noDeberiaTenerEstructuraCompletaCuandoFaltanCargos() {
        // Given
        Persona presidente = new Persona(PersonaId.generar(), new Nombre("Juan"), new Cargo("presidente"));
        
        // When
        partido.asignarPresidente(presidente);
        
        // Then
        assertFalse(partido.tieneEstructuraCompleta());
    }
    
    @Test
    void deberiaActualizarEstadisticas() {
        // Given
        Estadisticas nuevasEstadisticas = new Estadisticas(1, 2, 3, 4, 5);
        
        // When
        partido.actualizarEstadisticas(nuevasEstadisticas);
        
        // Then
        assertEquals(nuevasEstadisticas, partido.getEstadisticas());
        assertTrue(partido.tieneCargosAsignados());
    }
}