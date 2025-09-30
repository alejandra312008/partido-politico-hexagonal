# Respuestas del Cuestionario - Preguntas 1-8

## 📋 **PREGUNTAS SOBRE ENTIDADES Y VALUE OBJECTS**

### **1. ¿Qué características diferencian a una Entidad de un Value Object?**

**ENTIDAD:**
- Tiene **identidad única** (ID) que la distingue de otras
- Puede cambiar de estado a lo largo del tiempo
- Se identifica por su identidad, no por sus atributos
- Tiene ciclo de vida (nace, cambia, muere)
- Ejemplo: `PartidoPolitico` se identifica por su `PartidoId`

**VALUE OBJECT:**
- **No tiene identidad** (se identifica por sus valores)
- Es **inmutable** (no cambia una vez creado)
- Se puede reemplazar completamente
- Representa un concepto del dominio
- Ejemplo: `Nombre` se identifica por su valor "Partido Liberal"

### **2. Da un ejemplo de Entidad en tu CEA y explica su identidad**

**ENTIDAD: `PartidoPolitico`**
```java
public class PartidoPolitico {
    private PartidoId id;           // ID único del partido
    private Nombre nombre;          // Value Object
    private Eslogan eslogan;        // Value Object
    private Pais pais;              // Value Object
    private Persona presidente;     // Entidad
    private Persona secretario;     // Entidad
    private Persona tesorero;       // Entidad
    private Estadisticas estadisticas; // Value Object
}
```

**Identidad:** Cada partido se identifica por su `PartidoId` único, no por su nombre o eslogan. Dos partidos con el mismo nombre pero diferente ID son entidades distintas.

### **3. Da un ejemplo de Value Object en tu CEA y explica por qué debe ser inmutable**

**VALUE OBJECT: `Nombre`**
```java
public class Nombre {
    private final String valor;  // final = inmutable
    
    public Nombre(String valor) {
        // Validaciones en constructor
        if (valor == null || valor.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre no puede ser vacío");
        }
        this.valor = valor.trim();
    }
    
    // No hay setters - es inmutable
    public String getValor() { return valor; }
}
```

**Por qué es inmutable:** Un nombre no debe cambiar una vez creado. Si necesitas un nombre diferente, creas uno nuevo. Esto garantiza consistencia y evita efectos secundarios.

### **4. ¿Cómo se asegura que un VO no pueda crearse en un estado inválido?**

```java
public class Eslogan {
    private final String valor;
    
    public Eslogan(String valor) {
        // Validaciones en el constructor
        if (valor == null) {
            throw new IllegalArgumentException("El eslogan no puede ser null");
        }
        if (valor.trim().length() < 5) {
            throw new IllegalArgumentException("El eslogan debe tener al menos 5 caracteres");
        }
        if (valor.length() > 200) {
            throw new IllegalArgumentException("El eslogan no puede exceder 200 caracteres");
        }
        this.valor = valor.trim();
    }
    
    // No hay setters - solo getter
    public String getValor() { return valor; }
}
```

**Estrategias:**
- Validaciones en el constructor
- Campos `final` para inmutabilidad
- No setters, solo getters
- Lanzar excepciones para estados inválidos

### **5. Explica cómo relacionarías Entidades y VO dentro de un Agregado en tu CEA**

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
    
    // La raíz controla el acceso a las entidades internas
    public void asignarPresidente(Persona nuevoPresidente) {
        if (nuevoPresidente == null) {
            throw new IllegalArgumentException("El presidente no puede ser null");
        }
        this.presidente = nuevoPresidente;
    }
}
```

**Relaciones:**
- **Agregado raíz** controla el acceso a entidades internas
- **Value Objects** encapsulan reglas de validación
- **Entidades** pueden cambiar de estado
- **Raíz** garantiza consistencia interna

### **6. Diseña un Value Object para tu CEA en pseudocódigo**

```java
public class Estadisticas {
    private final int numPresidentes;
    private final int numGobernadores;
    private final int numAlcaldes;
    private final int numConcejales;
    private final int numCongresistas;
    
    public Estadisticas(int numPresidentes, int numGobernadores, 
                       int numAlcaldes, int numConcejales, int numCongresistas) {
        // Validaciones
        if (numPresidentes < 0) throw new IllegalArgumentException("Número de presidentes no puede ser negativo");
        if (numGobernadores < 0) throw new IllegalArgumentException("Número de gobernadores no puede ser negativo");
        // ... más validaciones
        
        this.numPresidentes = numPresidentes;
        this.numGobernadores = numGobernadores;
        this.numAlcaldes = numAlcaldes;
        this.numConcejales = numConcejales;
        this.numCongresistas = numCongresistas;
    }
    
    // Métodos de negocio
    public int getTotalCargos() {
        return numPresidentes + numGobernadores + numAlcaldes + numConcejales + numCongresistas;
    }
    
    // No hay setters - es inmutable
}
```

### **7. Diseña una Entidad simple de tu CEA en pseudocódigo**

```java
public class Persona {
    private PersonaId id;           // Identidad única
    private Nombre nombre;           // VO
    private Cargo cargo;            // VO (presidente, secretario, tesorero)
    
    public Persona(PersonaId id, Nombre nombre, Cargo cargo) {
        this.id = id;
        this.nombre = nombre;
        this.cargo = cargo;
    }
    
    // Puede cambiar de cargo
    public void cambiarCargo(Cargo nuevoCargo) {
        if (nuevoCargo == null) {
            throw new IllegalArgumentException("El cargo no puede ser null");
        }
        this.cargo = nuevoCargo;
    }
    
    // Getters
    public PersonaId getId() { return id; }
    public Nombre getNombre() { return nombre; }
    public Cargo getCargo() { return cargo; }
}
```

### **8. ¿Qué beneficios trae encapsular reglas dentro de VO en lugar de dejarlas en el servicio de aplicación?**

**BENEFICIOS:**

1. **Reutilización:** Las reglas están donde se necesitan, no dispersas
2. **Consistencia:** Imposible crear un VO inválido
3. **Mantenibilidad:** Cambios en reglas solo afectan al VO
4. **Legibilidad:** El código es más expresivo
5. **Testing:** Más fácil probar reglas aisladas

**EJEMPLO:**
```java
// ❌ MALO: Regla en servicio de aplicación
public class PartidoService {
    public void crearPartido(String nombre) {
        if (nombre == null || nombre.length() < 3) {
            throw new Exception("Nombre inválido");
        }
        // ...
    }
}

// ✅ BUENO: Regla encapsulada en VO
public class Nombre {
    public Nombre(String valor) {
        if (valor == null || valor.length() < 3) {
            throw new IllegalArgumentException("Nombre inválido");
        }
        this.valor = valor;
    }
}
```


