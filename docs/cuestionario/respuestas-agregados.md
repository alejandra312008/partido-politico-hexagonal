# Respuestas del Cuestionario - Preguntas sobre Agregados

## 📋 **PREGUNTAS SOBRE AGREGADOS EN DDD**

### **1. ¿Qué es un Agregado en DDD?**

**AGREGADO** es un patrón de DDD que:
- **Agrupa** entidades y value objects relacionados
- **Mantiene consistencia** dentro de un límite bien definido
- **Controla el acceso** a las entidades internas
- **Garantiza invariantes** del dominio
- **Es la unidad de transacción** en el dominio

### **2. ¿Cuál es el rol de la Raíz de Agregado (Aggregate Root)?**

**RAÍZ DE AGREGADO** es la única puerta de entrada que:
- **Controla el acceso** a las entidades internas
- **Garantiza invariantes** del dominio
- **Coordina cambios** entre entidades relacionadas
- **Mantiene consistencia** interna
- **Es la única referencia** externa al agregado

### **3. Identifica un Agregado principal en tu CEA**

**AGREGADO: `PartidoPolitico`**

```java
public class PartidoPolitico { // RAÍZ DEL AGREGADO
    private PartidoId id;                    // Identidad
    private Nombre nombre;                   // VO
    private Eslogan eslogan;                 // VO
    private Pais pais;                       // VO
    private Persona presidente;              // Entidad
    private Persona secretario;              // Entidad
    private Persona tesorero;                // Entidad
    private Estadisticas estadisticas;       // VO
}
```

### **4. Enumera las invariantes que tu Agregado debe garantizar**

**INVARIANTES DEL AGREGADO `PartidoPolitico`:**

1. **Estructura de liderazgo completa:**
   - Debe tener presidente, secretario y tesorero asignados
   - No puede haber cargos duplicados

2. **Consistencia de datos:**
   - El nombre no puede ser vacío
   - El eslogan debe tener al menos 5 caracteres
   - El país debe ser válido

3. **Estadísticas coherentes:**
   - Los números no pueden ser negativos
   - Debe reflejar la realidad del partido

4. **Identidad única:**
   - Cada partido tiene un ID único
   - No puede haber partidos duplicados

### **5. Explica cómo la RA controla el acceso a las entidades internas del Agregado**

**CONTROL DE ACCESO:**

```java
public class PartidoPolitico { // RAÍZ DEL AGREGADO
    private Persona presidente;    // Entidad interna
    private Persona secretario;     // Entidad interna
    private Persona tesorero;         // Entidad interna
    
    // MÉTODOS PÚBLICOS (única forma de acceso)
    public void asignarPresidente(Persona nuevoPresidente) {
        if (nuevoPresidente == null) {
            throw new IllegalArgumentException("El presidente no puede ser null");
        }
        if (nuevoPresidente.getCargo().esPresidente()) {
            throw new CargoDuplicadoException("La persona ya es presidente");
        }
        this.presidente = nuevoPresidente;
    }
    
    // NO hay setters directos - solo a través de métodos de negocio
}
```

**PRINCIPIOS:**
- **No hay setters directos** para entidades internas
- **Solo métodos de negocio** pueden modificar el estado
- **Validaciones** en cada operación
- **Eventos de dominio** se disparan automáticamente

### **6. Diseña en pseudocódigo la firma de un método en la RA que haga cumplir una invariante**

```java
public class PartidoPolitico {
    
    /**
     * Método que garantiza la invariante: "Un partido debe tener estructura completa"
     */
    public void validarEstructuraCompleta() {
        if (presidente == null) {
            throw new PartidoInvalidoException("El partido debe tener un presidente asignado");
        }
        if (secretario == null) {
            throw new PartidoInvalidoException("El partido debe tener un secretario asignado");
        }
        if (tesorero == null) {
            throw new PartidoInvalidoException("El partido debe tener un tesorero asignado");
        }
    }
    
    /**
     * Método que garantiza la invariante: "No puede haber cargos duplicados"
     */
    public void validarCargosUnicos() {
        if (presidente != null && secretario != null && 
            presidente.getId().equals(secretario.getId())) {
            throw new CargoDuplicadoException("Una persona no puede tener múltiples cargos");
        }
        // ... más validaciones
    }
}
```

### **7. ¿Qué riesgos existen si las invariantes no se definen ni aplican correctamente?**

**RIESGOS CRÍTICOS:**

1. **Inconsistencia de datos:**
   - Partidos sin presidente
   - Cargos duplicados
   - Estadísticas incorrectas

2. **Violación de reglas de negocio:**
   - Partidos incompletos
   - Datos inválidos
   - Estados imposibles

3. **Problemas de integridad:**
   - Corrupción de datos
   - Transacciones fallidas
   - Pérdida de información

4. **Dificultad de mantenimiento:**
   - Código frágil
   - Bugs difíciles de encontrar
   - Refactoring peligroso

### **8. ¿Cómo relacionarías Agregados entre sí en tu CEA?**

**RELACIONES ENTRE AGREGADOS:**

```java
// AGREGADO 1: PartidoPolitico
public class PartidoPolitico {
    private PartidoId id;
    private List<MilitanteId> militantes; // Solo IDs, no objetos completos
    private List<CandidaturaId> candidaturas; // Solo IDs
}

// AGREGADO 2: Militante
public class Militante {
    private MilitanteId id;
    private PartidoId partidoId; // Referencia al partido
    private Nombre nombre;
}

// AGREGADO 3: Candidatura
public class Candidatura {
    private CandidaturaId id;
    private PartidoId partidoId; // Referencia al partido
    private PersonaId candidatoId; // Referencia al candidato
}
```

**PRINCIPIOS:**
- **Solo referencias por ID** entre agregados
- **No objetos completos** como atributos
- **Transacciones separadas** para cada agregado
- **Eventos de dominio** para comunicación
- **Servicios de aplicación** coordinan entre agregados




