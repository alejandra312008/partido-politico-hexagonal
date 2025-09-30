# Respuestas del Cuestionario - Preguntas sobre Patrones de Diseño

## 📋 **PREGUNTAS SOBRE PATRONES DE DISEÑO EN EL DOMINIO**

### **1. ¿Qué aporta el patrón Factory en la creación de Entidades o VO?**

**BENEFICIOS DEL PATRÓN FACTORY:**

- **Encapsula lógica de creación** compleja
- **Centraliza validaciones** iniciales
- **Simplifica la creación** de objetos
- **Oculta detalles** de implementación
- **Permite variaciones** en la creación
- **Facilita testing** con mocks
- **Mantiene consistencia** en la creación

### **2. Diseña un Factory en pseudocódigo para tu CEA**

**FACTORY: `PartidoPoliticoFactory`**

```java
/**
 * Factory para crear instancias de PartidoPolitico.
 * Encapsula la lógica de creación y validación inicial.
 */
public class PartidoPoliticoFactory {
    
    /**
     * Crea un nuevo partido político con los datos básicos.
     * @param nombre Nombre del partido
     * @param eslogan Eslogan del partido
     * @param pais País del partido
     * @return PartidoPolitico creado
     * @throws IllegalArgumentException si los datos son inválidos
     */
    public static PartidoPolitico crearPartido(String nombre, String eslogan, String pais) {
        // Validaciones previas
        if (nombre == null || nombre.trim().isEmpty()) {
            throw new IllegalArgumentException("El nombre del partido es requerido");
        }
        if (eslogan == null || eslogan.trim().isEmpty()) {
            throw new IllegalArgumentException("El eslogan del partido es requerido");
        }
        if (pais == null || pais.trim().isEmpty()) {
            throw new IllegalArgumentException("El país del partido es requerido");
        }
        
        // Crear objetos con validaciones
        PartidoId id = PartidoId.generar();
        Nombre nombreVO = new Nombre(nombre);
        Eslogan esloganVO = new Eslogan(eslogan);
        Pais paisVO = new Pais(pais);
        
        // Crear el partido
        return new PartidoPolitico(id, nombreVO, esloganVO, paisVO);
    }
    
    /**
     * Crea un partido político con ID específico (para casos de reconstrucción).
     */
    public static PartidoPolitico crearPartidoConId(String id, String nombre, String eslogan, String pais) {
        if (id == null || id.trim().isEmpty()) {
            throw new IllegalArgumentException("El ID del partido es requerido");
        }
        
        PartidoId partidoId = new PartidoId(id);
        Nombre nombreVO = new Nombre(nombre);
        Eslogan esloganVO = new Eslogan(eslogan);
        Pais paisVO = new Pais(pais);
        
        return new PartidoPolitico(partidoId, nombreVO, esloganVO, paisVO);
    }
    
    /**
     * Crea un partido político completo con estructura de liderazgo.
     */
    public static PartidoPolitico crearPartidoCompleto(String nombre, String eslogan, String pais,
                                                      String presidente, String secretario, String tesorero) {
        // Crear partido básico
        PartidoPolitico partido = crearPartido(nombre, eslogan, pais);
        
        // Crear personas para cargos
        Persona presidentePersona = PersonaFactory.crearPresidente(presidente);
        Persona secretarioPersona = PersonaFactory.crearSecretario(secretario);
        Persona tesoreroPersona = PersonaFactory.crearTesorero(tesorero);
        
        // Asignar cargos
        partido.asignarPresidente(presidentePersona);
        partido.asignarSecretario(secretarioPersona);
        partido.asignarTesorero(tesoreroPersona);
        
        return partido;
    }
}
```

### **3. ¿Qué aporta el patrón Specification para reglas de validación complejas?**

**BENEFICIOS DEL PATRÓN SPECIFICATION:**

- **Encapsula reglas** de validación complejas
- **Permite composición** de reglas (AND, OR, NOT)
- **Facilita testing** de reglas aisladas
- **Mantiene reglas** reutilizables
- **Separa lógica** de validación del dominio
- **Permite variaciones** en las reglas

### **4. Escribe un ejemplo de Specification en pseudocódigo para tu CEA**

**SPECIFICATION: `PartidoValidoSpecification`**

```java
/**
 * Specification que valida si un partido político es válido según las reglas de negocio.
 */
public class PartidoValidoSpecification {
    
    /**
     * Valida si un partido tiene estructura completa de liderazgo.
     */
    public static Specification<PartidoPolitico> tieneEstructuraCompleta() {
        return partido -> partido.tieneEstructuraCompleta();
    }
    
    /**
     * Valida si un partido tiene estadísticas válidas.
     */
    public static Specification<PartidoPolitico> tieneEstadisticasValidas() {
        return partido -> {
            Estadisticas stats = partido.getEstadisticas();
            return stats.getNumPresidentes() >= 0 &&
                   stats.getNumGobernadores() >= 0 &&
                   stats.getNumAlcaldes() >= 0 &&
                   stats.getNumConcejales() >= 0 &&
                   stats.getNumCongresistas() >= 0;
        };
    }
    
    /**
     * Valida si un partido es exitoso (tiene al menos un cargo).
     */
    public static Specification<PartidoPolitico> esExitoso() {
        return partido -> partido.tieneCargosAsignados();
    }
    
    /**
     * Valida si un partido está en un país específico.
     */
    public static Specification<PartidoPolitico> estaEnPais(String pais) {
        return partido -> partido.getPais().getValor().equalsIgnoreCase(pais);
    }
    
    /**
     * Combina múltiples specifications con AND.
     */
    public static Specification<PartidoPolitico> partidoCompletoYExitoso() {
        return tieneEstructuraCompleta()
                .and(tieneEstadisticasValidas())
                .and(esExitoso());
    }
    
    /**
     * Combina múltiples specifications con OR.
     */
    public static Specification<PartidoPolitico> partidoValidoEnCualquierPais() {
        return estaEnPais("Colombia")
                .or(estaEnPais("México"))
                .or(estaEnPais("Argentina"));
    }
}

/**
 * Interfaz base para specifications.
 */
public interface Specification<T> {
    boolean isSatisfiedBy(T candidate);
    
    default Specification<T> and(Specification<T> other) {
        return candidate -> this.isSatisfiedBy(candidate) && other.isSatisfiedBy(candidate);
    }
    
    default Specification<T> or(Specification<T> other) {
        return candidate -> this.isSatisfiedBy(candidate) || other.isSatisfiedBy(candidate);
    }
    
    default Specification<T> not() {
        return candidate -> !this.isSatisfiedBy(candidate);
    }
}
```

### **5. ¿Qué aporta el patrón Strategy en reglas variables?**

**BENEFICIOS DEL PATRÓN STRATEGY:**

- **Permite variaciones** en algoritmos
- **Facilita extensión** de funcionalidad
- **Mantiene reglas** intercambiables
- **Separa lógica** de implementación
- **Facilita testing** con diferentes estrategias
- **Permite configuración** dinámica

### **6. Explica dónde aplicarías Strategy en tu CEA**

**ESTRATEGIAS IDENTIFICADAS:**

1. **Estrategia de Cálculo de Éxito:**
```java
// Interfaz de la estrategia
public interface EstrategiaCalculoExito {
    double calcularExito(PartidoPolitico partido);
}

// Implementación Conservadora
public class EstrategiaConservadora implements EstrategiaCalculoExito {
    @Override
    public double calcularExito(PartidoPolitico partido) {
        // Solo cuenta presidentes y gobernadores
        Estadisticas stats = partido.getEstadisticas();
        int totalCargos = stats.getNumPresidentes() + stats.getNumGobernadores();
        return totalCargos > 0 ? 1.0 : 0.0;
    }
}

// Implementación Progresiva
public class EstrategiaProgresiva implements EstrategiaCalculoExito {
    @Override
    public double calcularExito(PartidoPolitico partido) {
        // Cuenta todos los cargos con pesos diferentes
        Estadisticas stats = partido.getEstadisticas();
        double puntuacion = (stats.getNumPresidentes() * 10.0) +
                          (stats.getNumGobernadores() * 5.0) +
                          (stats.getNumAlcaldes() * 3.0) +
                          (stats.getNumConcejales() * 1.0) +
                          (stats.getNumCongresistas() * 2.0);
        return Math.min(puntuacion / 100.0, 1.0);
    }
}
```

2. **Estrategia de Validación de Cargos:**
```java
public interface EstrategiaValidacionCargos {
    boolean validarAsignacion(Persona persona, Cargo cargo, PartidoPolitico partido);
}

public class EstrategiaValidacionEstricta implements EstrategiaValidacionCargos {
    @Override
    public boolean validarAsignacion(Persona persona, Cargo cargo, PartidoPolitico partido) {
        // Validación estricta: no permite cargos duplicados
        return !partido.tieneCargoAsignado(cargo);
    }
}

public class EstrategiaValidacionFlexible implements EstrategiaValidacionCargos {
    @Override
    public boolean validarAsignacion(Persona persona, Cargo cargo, PartidoPolitico partido) {
        // Validación flexible: permite reasignación de cargos
        return true;
    }
}
```

### **7. ¿Por qué se dice que el Domain Service también es un patrón de diseño?**

**DOMAIN SERVICE COMO PATRÓN DE DISEÑO:**

- **Encapsula lógica** que no pertenece a una entidad
- **Coordina operaciones** entre múltiples objetos
- **Implementa reglas** de negocio complejas
- **Mantiene estado** del dominio (aunque sea stateless)
- **Facilita testing** y mantenimiento
- **Separa responsabilidades** del dominio

**EJEMPLO: `CoordinadorCargos`**

```java
/**
 * Servicio de dominio que coordina la asignación de cargos.
 * Implementa el patrón Domain Service.
 */
public class CoordinadorCargos {
    
    /**
     * Coordina la asignación de un cargo a una persona.
     * @param partido El partido político
     * @param persona La persona a asignar
     * @param cargo El cargo a asignar
     * @param estrategia La estrategia de validación a usar
     */
    public void asignarCargo(PartidoPolitico partido, Persona persona, Cargo cargo, 
                           EstrategiaValidacionCargos estrategia) {
        // Validar usando la estrategia
        if (!estrategia.validarAsignacion(persona, cargo, partido)) {
            throw new CargoDuplicadoException("No se puede asignar el cargo");
        }
        
        // Asignar según el cargo
        switch (cargo.getValor()) {
            case "presidente":
                partido.asignarPresidente(persona);
                break;
            case "secretario":
                partido.asignarSecretario(persona);
                break;
            case "tesorero":
                partido.asignarTesorero(persona);
                break;
            default:
                throw new IllegalArgumentException("Cargo no válido");
        }
    }
}
```




