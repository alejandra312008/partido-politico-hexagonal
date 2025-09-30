package com.partidopolitico.domain.valueobjects;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.assertj.core.api.Assertions.*;

/**
 * Tests para el Value Object Nombre.
 * Verifica que las reglas de validación se cumplan correctamente.
 */
class NombreTest {
    
    @Test
    @DisplayName("Debería crear un nombre válido")
    void deberiaCrearNombreValido() {
        // Given
        String valor = "Partido Liberal";
        
        // When
        Nombre nombre = new Nombre(valor);
        
        // Then
        assertThat(nombre.getValor()).isEqualTo("Partido Liberal");
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando el nombre es null")
    void deberiaLanzarExcepcionCuandoNombreEsNull() {
        // When & Then
        assertThatThrownBy(() -> new Nombre(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El nombre no puede ser null");
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando el nombre está vacío")
    void deberiaLanzarExcepcionCuandoNombreEstaVacio() {
        // When & Then
        assertThatThrownBy(() -> new Nombre(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El nombre no puede estar vacío");
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando el nombre es muy corto")
    void deberiaLanzarExcepcionCuandoNombreEsMuyCorto() {
        // When & Then
        assertThatThrownBy(() -> new Nombre("AB"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El nombre debe tener al menos 3 caracteres");
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando el nombre es muy largo")
    void deberiaLanzarExcepcionCuandoNombreEsMuyLargo() {
        // Given
        String nombreLargo = "A".repeat(101);
        
        // When & Then
        assertThatThrownBy(() -> new Nombre(nombreLargo))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("El nombre no puede exceder 100 caracteres");
    }
    
    @Test
    @DisplayName("Debería trimear espacios en blanco")
    void deberiaTrimearEspaciosEnBlanco() {
        // Given
        String valor = "  Partido Liberal  ";
        
        // When
        Nombre nombre = new Nombre(valor);
        
        // Then
        assertThat(nombre.getValor()).isEqualTo("Partido Liberal");
    }
    
    @Test
    @DisplayName("Debería ser igual cuando tienen el mismo valor")
    void deberiaSerIgualCuandoTienenElMismoValor() {
        // Given
        Nombre nombre1 = new Nombre("Partido Liberal");
        Nombre nombre2 = new Nombre("Partido Liberal");
        
        // When & Then
        assertThat(nombre1).isEqualTo(nombre2);
        assertThat(nombre1.hashCode()).isEqualTo(nombre2.hashCode());
    }
    
    @Test
    @DisplayName("Debería ser diferente cuando tienen valores diferentes")
    void deberiaSerDiferenteCuandoTienenValoresDiferentes() {
        // Given
        Nombre nombre1 = new Nombre("Partido Liberal");
        Nombre nombre2 = new Nombre("Partido Conservador");
        
        // When & Then
        assertThat(nombre1).isNotEqualTo(nombre2);
    }
}

