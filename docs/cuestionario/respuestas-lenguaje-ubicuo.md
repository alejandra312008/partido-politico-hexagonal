# Respuestas: Lenguaje Ubicuo y Relaciones entre Elementos DDD

## Relación entre elementos y Lenguaje Ubicuo

### Explica cómo se relacionan entre sí Entidades, VO, Agregados, Servicios, Eventos y Excepciones.

**Entidades:**
- Tienen identidad única (PartidoId, PersonaId)
- Pueden cambiar de estado a lo largo del tiempo
- Ejemplo: `PartidoPolitico`, `Persona`

**Value Objects (VO):**
- Inmutables, se comparan por valor
- Encapsulan conceptos del dominio
- Ejemplo: `Nombre`, `Eslogan`, `Pais`, `Estadisticas`

**Agregados:**
- Contienen entidades y value objects
- Controlan la consistencia interna
- Ejemplo: `PartidoPolitico` (agregado raíz)

**Servicios:**
- Encapsulan lógica que no pertenece a una entidad específica
- Ejemplo: `ValidadorPartido`, `CalculadoraEstadisticas`

**Eventos:**
- Capturan sucesos importantes del dominio
- Ejemplo: `PartidoCreado`, `CargoAsignado`, `EstadisticaActualizada`

**Excepciones:**
- Representan violaciones de reglas de negocio
- Ejemplo: `CargoDuplicadoException`, `PartidoInvalidoException`

### Código de ejemplo - Relaciones:

```java
// Agregado que contiene entidades y value objects
public class PartidoPolitico {
    private final PartidoId id;           // Entidad
    private Nombre nombre;                 // Value Object
    private Eslogan eslogan;               // Value Object
    private Pais pais;                     // Value Object
    private Persona presidente;           // Entidad
    private Estadisticas estadisticas;     // Value Object
    
    // Método que dispara eventos
    public void asignarPresidente(Persona nuevoPresidente) {
        if (nuevoPresidente.getCargo().esPresidente()) {
            throw new CargoDuplicadoException("La persona ya es presidente");
        }
        this.presidente = nuevoPresidente;
        this.eventosDominio.add(new CargoAsignado(id, nuevoPresidente.getId(), "presidente"));
    }
}
```

## Lenguaje Ubicuo

### Explica cómo tu Lenguaje Ubicuo guía la creación de clases, métodos y nombres en tu código.

**1. Nombres de Clases que Reflejan Conceptos del Dominio:**

```java
// Conceptos específicos del dominio político
public class PartidoPolitico { }      // Partido político
public class Persona { }              // Persona en el contexto político
public class Estadisticas { }         // Estadísticas de cargos
public class ValidadorPartido { }     // Validador de reglas de negocio
```

**2. Métodos que Expresan Acciones del Dominio:**

```java
// Acciones específicas del dominio político
public void asignarPresidente(Persona nuevoPresidente)
public void asignarSecretario(Persona nuevoSecretario) 
public void asignarTesorero(Persona nuevoTesorero)
public void actualizarEstadisticas(Estadisticas nuevasEstadisticas)

// Consultas que expresan reglas de negocio
public boolean tieneEstructuraCompleta()
public boolean tieneCargosAsignados()
```

**3. Value Objects que Encapsulan Conceptos:**

```java
// Conceptos específicos del dominio político
public class Nombre {
    private final String valor;
    // Validaciones del dominio: no puede estar vacío, mínimo 2 caracteres
}

public class Eslogan {
    private final String valor;
    // Representa el eslogan del partido político
}

public class Estadisticas {
    private final int numPresidentes;
    private final int numGobernadores;
    private final int numAlcaldes;
    private final int numConcejales;
    private final int numCongresistas;
}
```

**4. Eventos que Reflejan Sucesos Reales:**

```java
// Eventos que ocurren en el mundo real del dominio político
public class PartidoCreado {
    private final PartidoId partidoId;
    private final Nombre nombre;
    private final Eslogan eslogan;
    private final Pais pais;
}

public class CargoAsignado {
    private final PartidoId partidoId;
    private final PersonaId personaId;
    private final String cargo;
}
```

**5. Excepciones que Expresan Violaciones de Reglas:**

```java
// Excepciones que reflejan reglas del dominio político
public class CargoDuplicadoException extends RuntimeException {
    public CargoDuplicadoException(String mensaje) {
        super(mensaje);
    }
}

public class PartidoInvalidoException extends RuntimeException {
    public PartidoInvalidoException(String mensaje) {
        super(mensaje);
    }
}
```

### ¿Qué consecuencias hay si el código no refleja el Lenguaje Ubicuo acordado con los expertos del dominio?

**Consecuencias negativas:**

1. **Pérdida de comunicación**: Los desarrolladores no entienden el dominio
2. **Código difícil de mantener**: No hay correspondencia entre código y dominio
3. **Reglas de negocio perdidas**: Las validaciones no reflejan la realidad del dominio
4. **Dificultad para evolucionar**: Cambios en el dominio no se reflejan en el código
5. **Malentendidos**: Los expertos del dominio no pueden validar el código

### ¿Cómo mantendrías actualizado el Lenguaje Ubicuo durante la evolución de tu CEA?

**Estrategias para mantener el Lenguaje Ubicuo actualizado:**

1. **Reuniones regulares con expertos del dominio**
2. **Refactoring continuo** para alinear código con dominio
3. **Documentación viva** que evolucione con el dominio
4. **Tests que documenten** el comportamiento esperado del dominio
5. **Eventos de dominio** que capturen cambios importantes
6. **Glosario compartido** entre desarrolladores y expertos
7. **Retrospectivas** para identificar desalineaciones
