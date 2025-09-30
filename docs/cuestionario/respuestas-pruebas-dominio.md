# Respuestas: Pruebas de Dominio

## Explica por qué los tests del dominio deben ser rápidos y sin infraestructura.

**Razones para tests rápidos y sin infraestructura:**

1. **Feedback rápido**: Los desarrolladores necesitan confirmación inmediata de que el código funciona
2. **Ejecución frecuente**: Se ejecutan en cada cambio de código
3. **Sin dependencias externas**: No requieren base de datos, servicios web, etc.
4. **Confiabilidad**: No fallan por problemas de infraestructura
5. **Aislamiento**: Prueban solo la lógica de dominio, no la infraestructura

## Diseña un test de un Value Object en tu CEA (ej. Email, Money).

### Test del Value Object `Nombre`:

```java
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class NombreTest {
    
    @Test
    @DisplayName("Debería crear un nombre válido")
    public void deberiaCrearNombreValido() {
        // Given
        String valorValido = "Juan Pérez";
        
        // When
        Nombre nombre = new Nombre(valorValido);
        
        // Then
        assertEquals("Juan Pérez", nombre.getValor());
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando el nombre es null")
    public void deberiaLanzarExcepcionCuandoNombreEsNull() {
        // Given
        String nombreNull = null;
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Nombre(nombreNull)
        );
        assertEquals("El nombre no puede ser null", exception.getMessage());
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando el nombre está vacío")
    public void deberiaLanzarExcepcionCuandoNombreEstaVacio() {
        // Given
        String nombreVacio = "   ";
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Nombre(nombreVacio)
        );
        assertEquals("El nombre no puede estar vacío", exception.getMessage());
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando el nombre es muy corto")
    public void deberiaLanzarExcepcionCuandoNombreEsMuyCorto() {
        // Given
        String nombreCorto = "A";
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Nombre(nombreCorto)
        );
        assertEquals("El nombre debe tener al menos 2 caracteres", exception.getMessage());
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando el nombre es muy largo")
    public void deberiaLanzarExcepcionCuandoNombreEsMuyLargo() {
        // Given
        String nombreLargo = "A".repeat(101);
        
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Nombre(nombreLargo)
        );
        assertEquals("El nombre no puede exceder 100 caracteres", exception.getMessage());
    }
    
    @Test
    @DisplayName("Debería ser igual cuando los valores son iguales")
    public void deberiaSerIgualCuandoLosValoresSonIguales() {
        // Given
        Nombre nombre1 = new Nombre("Juan Pérez");
        Nombre nombre2 = new Nombre("Juan Pérez");
        
        // When & Then
        assertEquals(nombre1, nombre2);
        assertEquals(nombre1.hashCode(), nombre2.hashCode());
    }
    
    @Test
    @DisplayName("Debería ser diferente cuando los valores son diferentes")
    public void deberiaSerDiferenteCuandoLosValoresSonDiferentes() {
        // Given
        Nombre nombre1 = new Nombre("Juan Pérez");
        Nombre nombre2 = new Nombre("María García");
        
        // When & Then
        assertNotEquals(nombre1, nombre2);
    }
}
```

### Test del Value Object `Estadisticas`:

```java
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.junit.jupiter.api.Assertions.*;

public class EstadisticasTest {
    
    @Test
    @DisplayName("Debería crear estadísticas válidas")
    public void deberiaCrearEstadisticasValidas() {
        // Given
        int presidentes = 2;
        int gobernadores = 5;
        int alcaldes = 10;
        int concejales = 25;
        int congresistas = 8;
        
        // When
        Estadisticas estadisticas = new Estadisticas(presidentes, gobernadores, alcaldes, concejales, congresistas);
        
        // Then
        assertEquals(2, estadisticas.getNumPresidentes());
        assertEquals(5, estadisticas.getNumGobernadores());
        assertEquals(10, estadisticas.getNumAlcaldes());
        assertEquals(25, estadisticas.getNumConcejales());
        assertEquals(8, estadisticas.getNumCongresistas());
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando hay valores negativos")
    public void deberiaLanzarExcepcionCuandoHayValoresNegativos() {
        // When & Then
        IllegalArgumentException exception = assertThrows(
            IllegalArgumentException.class,
            () -> new Estadisticas(-1, 0, 0, 0, 0)
        );
        assertEquals("El número de presidentes no puede ser negativo", exception.getMessage());
    }
    
    @Test
    @DisplayName("Debería calcular el total de cargos correctamente")
    public void deberiaCalcularTotalCargosCorrectamente() {
        // Given
        Estadisticas estadisticas = new Estadisticas(2, 5, 10, 25, 8);
        
        // When
        int total = estadisticas.getTotalCargos();
        
        // Then
        assertEquals(50, total);
    }
    
    @Test
    @DisplayName("Debería indicar que tiene cargos cuando hay al menos uno")
    public void deberiaIndicarQueTieneCargosCuandoHayAlMenosUno() {
        // Given
        Estadisticas estadisticas = new Estadisticas(0, 0, 1, 0, 0);
        
        // When
        boolean tieneCargos = estadisticas.tieneCargos();
        
        // Then
        assertTrue(tieneCargos);
    }
    
    @Test
    @DisplayName("Debería indicar que no tiene cargos cuando todos son cero")
    public void deberiaIndicarQueNoTieneCargosCuandoTodosSonCero() {
        // Given
        Estadisticas estadisticas = new Estadisticas(0, 0, 0, 0, 0);
        
        // When
        boolean tieneCargos = estadisticas.tieneCargos();
        
        // Then
        assertFalse(tieneCargos);
    }
}
```

## Diseña un test de una Entidad/Agregado en tu CEA que verifique una invariante.

### Test del Agregado `PartidoPolitico` - Invariante de Estructura Completa:

```java
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;
import com.partidopolitico.domain.entities.PartidoId;
import com.partidopolitico.domain.entities.Persona;
import com.partidopolitico.domain.entities.PersonaId;
import com.partidopolitico.domain.valueobjects.*;

public class PartidoPoliticoTest {
    
    private PartidoPolitico partido;
    private PartidoId partidoId;
    private Nombre nombrePartido;
    private Eslogan eslogan;
    private Pais pais;
    
    @BeforeEach
    public void setUp() {
        partidoId = new PartidoId("PART-001");
        nombrePartido = new Nombre("Partido Democrático");
        eslogan = new Eslogan("Por un futuro mejor");
        pais = new Pais("Colombia");
        
        partido = new PartidoPolitico(partidoId, nombrePartido, eslogan, pais);
    }
    
    @Test
    @DisplayName("Debería crear un partido político válido")
    public void deberiaCrearPartidoPoliticoValido() {
        // Then
        assertNotNull(partido);
        assertEquals(partidoId, partido.getId());
        assertEquals(nombrePartido, partido.getNombre());
        assertEquals(eslogan, partido.getEslogan());
        assertEquals(pais, partido.getPais());
    }
    
    @Test
    @DisplayName("Debería asignar presidente correctamente")
    public void deberiaAsignarPresidenteCorrectamente() {
        // Given
        PersonaId personaId = new PersonaId("PER-001");
        Nombre nombrePersona = new Nombre("Juan Pérez");
        Cargo cargo = new Cargo("presidente");
        Persona presidente = new Persona(personaId, nombrePersona, cargo);
        
        // When
        partido.asignarPresidente(presidente);
        
        // Then
        assertEquals(presidente, partido.getPresidente());
        assertTrue(partido.getEventosDominio().stream()
            .anyMatch(evento -> evento instanceof CargoAsignado));
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando se asigna presidente duplicado")
    public void deberiaLanzarExcepcionCuandoSeAsignaPresidenteDuplicado() {
        // Given
        PersonaId personaId = new PersonaId("PER-001");
        Nombre nombrePersona = new Nombre("Juan Pérez");
        Cargo cargo = new Cargo("presidente");
        Persona presidente = new Persona(personaId, nombrePersona, cargo);
        
        // When
        partido.asignarPresidente(presidente);
        
        // Then
        CargoDuplicadoException exception = assertThrows(
            CargoDuplicadoException.class,
            () -> partido.asignarPresidente(presidente)
        );
        assertEquals("La persona ya es presidente", exception.getMessage());
    }
    
    @Test
    @DisplayName("Debería verificar invariante: estructura completa")
    public void deberiaVerificarInvarianteEstructuraCompleta() {
        // Given - Partido sin estructura completa
        assertFalse(partido.tieneEstructuraCompleta());
        
        // When - Asignar presidente, secretario y tesorero
        PersonaId presidenteId = new PersonaId("PER-001");
        Persona presidente = new Persona(presidenteId, new Nombre("Juan Pérez"), new Cargo("presidente"));
        
        PersonaId secretarioId = new PersonaId("PER-002");
        Persona secretario = new Persona(secretarioId, new Nombre("María García"), new Cargo("secretario"));
        
        PersonaId tesoreroId = new PersonaId("PER-003");
        Persona tesorero = new Persona(tesoreroId, new Nombre("Carlos López"), new Cargo("tesorero"));
        
        partido.asignarPresidente(presidente);
        partido.asignarSecretario(secretario);
        partido.asignarTesorero(tesorero);
        
        // Then - Verificar invariante
        assertTrue(partido.tieneEstructuraCompleta());
    }
    
    @Test
    @DisplayName("Debería verificar invariante: cargos asignados")
    public void deberiaVerificarInvarianteCargosAsignados() {
        // Given - Partido sin cargos
        assertFalse(partido.tieneCargosAsignados());
        
        // When - Actualizar estadísticas con cargos
        Estadisticas estadisticas = new Estadisticas(1, 2, 3, 4, 5);
        partido.actualizarEstadisticas(estadisticas);
        
        // Then - Verificar invariante
        assertTrue(partido.tieneCargosAsignados());
    }
    
    @Test
    @DisplayName("Debería actualizar estadísticas correctamente")
    public void deberiaActualizarEstadisticasCorrectamente() {
        // Given
        Estadisticas nuevasEstadisticas = new Estadisticas(2, 5, 10, 25, 8);
        
        // When
        partido.actualizarEstadisticas(nuevasEstadisticas);
        
        // Then
        assertEquals(nuevasEstadisticas, partido.getEstadisticas());
        assertTrue(partido.getEventosDominio().stream()
            .anyMatch(evento -> evento instanceof EstadisticaActualizada));
    }
    
    @Test
    @DisplayName("Debería generar evento de dominio al crear partido")
    public void deberiaGenerarEventoDominioAlCrearPartido() {
        // Then
        assertTrue(partido.getEventosDominio().stream()
            .anyMatch(evento -> evento instanceof PartidoCreado));
    }
}
```

### Test del Servicio de Dominio `ValidadorPartido`:

```java
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class ValidadorPartidoTest {
    
    private ValidadorPartido validador;
    private PartidoPolitico partido;
    
    @BeforeEach
    public void setUp() {
        validador = new ValidadorPartido();
        partido = new PartidoPolitico(
            new PartidoId("PART-001"),
            new Nombre("Partido Democrático"),
            new Eslogan("Por un futuro mejor"),
            new Pais("Colombia")
        );
    }
    
    @Test
    @DisplayName("Debería validar estructura de liderazgo completa")
    public void deberiaValidarEstructuraLiderazgoCompleta() {
        // Given - Partido con estructura completa
        partido.asignarPresidente(new Persona(new PersonaId("PER-001"), new Nombre("Juan Pérez"), new Cargo("presidente")));
        partido.asignarSecretario(new Persona(new PersonaId("PER-002"), new Nombre("María García"), new Cargo("secretario")));
        partido.asignarTesorero(new Persona(new PersonaId("PER-003"), new Nombre("Carlos López"), new Cargo("tesorero")));
        
        // When & Then - No debería lanzar excepción
        assertDoesNotThrow(() -> validador.validarEstructuraLiderazgo(partido));
    }
    
    @Test
    @DisplayName("Debería lanzar excepción cuando la estructura no está completa")
    public void deberiaLanzarExcepcionCuandoEstructuraNoEstaCompleta() {
        // When & Then
        PartidoInvalidoException exception = assertThrows(
            PartidoInvalidoException.class,
            () -> validador.validarEstructuraLiderazgo(partido)
        );
        assertEquals("El partido debe tener presidente, secretario y tesorero asignados", exception.getMessage());
    }
    
    @Test
    @DisplayName("Debería verificar que el partido está completo")
    public void deberiaVerificarQuePartidoEstaCompleto() {
        // Given - Partido completo
        partido.asignarPresidente(new Persona(new PersonaId("PER-001"), new Nombre("Juan Pérez"), new Cargo("presidente")));
        partido.asignarSecretario(new Persona(new PersonaId("PER-002"), new Nombre("María García"), new Cargo("secretario")));
        partido.asignarTesorero(new Persona(new PersonaId("PER-003"), new Nombre("Carlos López"), new Cargo("tesorero")));
        partido.actualizarEstadisticas(new Estadisticas(1, 2, 3, 4, 5));
        
        // When
        boolean esCompleto = validador.esPartidoCompleto(partido);
        
        // Then
        assertTrue(esCompleto);
    }
}
```

## Características de los Tests de Dominio

**Tests rápidos:**
- Ejecutan en milisegundos
- No requieren base de datos
- No hacen llamadas HTTP
- Solo prueban lógica de dominio

**Tests sin infraestructura:**
- No dependen de bases de datos
- No requieren servicios externos
- Usan mocks cuando es necesario
- Se ejecutan en memoria

**Tests que documentan el dominio:**
- Nombres descriptivos que explican el comportamiento
- Casos de prueba que reflejan reglas de negocio
- Validación de invariantes del dominio
- Verificación de eventos de dominio
