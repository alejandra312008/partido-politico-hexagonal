package com.partidopolitico.domain.valueobjects;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

/**
 * Tests para el Value Object Eslogan.
 */
class EsloganTest {
    
    @Test
    void deberiaCrearEsloganValido() {
        // Given
        String textoValido = "Por un país mejor";
        
        // When
        Eslogan eslogan = new Eslogan(textoValido);
        
        // Then
        assertEquals("Por un país mejor", eslogan.getValor());
    }
    
    @Test
    void deberiaFallarConTextoNull() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> {
            new Eslogan(null);
        });
    }
    
    @Test
    void deberiaFallarConTextoVacio() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> {
            new Eslogan("   ");
        });
    }
    
    @Test
    void deberiaFallarConTextoMuyCorto() {
        // When & Then
        assertThrows(IllegalArgumentException.class, () -> {
            new Eslogan("Hola");
        });
    }
    
    @Test
    void deberiaFallarConTextoMuyLargo() {
        // When & Then
        String textoLargo = "a".repeat(201);
        assertThrows(IllegalArgumentException.class, () -> {
            new Eslogan(textoLargo);
        });
    }
    
    @Test
    void deberiaSerIgualPorValor() {
        // Given
        Eslogan eslogan1 = new Eslogan("Por un país mejor");
        Eslogan eslogan2 = new Eslogan("Por un país mejor");
        
        // When & Then
        assertEquals(eslogan1, eslogan2);
        assertEquals(eslogan1.hashCode(), eslogan2.hashCode());
    }
}

