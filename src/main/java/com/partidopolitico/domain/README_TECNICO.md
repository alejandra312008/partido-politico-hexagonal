# README Técnico - Capa de Dominio

## 🎯 Propósito

La capa de dominio implementa el **Domain-Driven Design (DDD)** para el caso de estudio **Partido Político**. Esta capa es la más estable del sistema y no tiene dependencias externas.

## 📁 Estructura del Paquete `/domain`

```
domain/
├── entities/             # Entidades del dominio
│   ├── PartidoId.java           # Identidad del partido
│   ├── PersonaId.java           # Identidad de la persona
│   └── Persona.java             # Entidad Persona
├── valueobjects/         # Value Objects inmutables
│   ├── Nombre.java             # Nombre del partido
│   ├── Eslogan.java            # Eslogan del partido
│   ├── Pais.java               # País del partido
│   ├── Cargo.java              # Cargo de una persona
│   └── Estadisticas.java       # Estadísticas del partido
├── aggregates/           # Agregados y sus raíces
│   └── PartidoPolitico.java    # Agregado raíz
├── services/             # Servicios de Dominio
│   ├── CalculadoraEstadisticas.java
│   └── ValidadorPartido.java
├── events/               # Eventos de Dominio
│   ├── PartidoCreado.java
│   ├── CargoAsignado.java
│   └── EstadisticaActualizada.java
├── exceptions/           # Excepciones de Dominio
│   ├── PartidoInvalidoException.java
│   ├── CargoDuplicadoException.java
│   └── EstadisticaInvalidaException.java
└── factories/            # Factories para creación
    ├── PartidoPoliticoFactory.java
    └── PersonaFactory.java
```

## 🏗️ Elementos del Dominio

### **Entidades**
- **PartidoPolitico**: Agregado raíz que controla la consistencia
- **Persona**: Representa a presidente, secretario, tesorero

### **Value Objects**
- **Nombre**: Nombre del partido (3-100 caracteres)
- **Eslogan**: Eslogan del partido (5-200 caracteres)
- **Pais**: País del partido (2-50 caracteres)
- **Cargo**: Cargo de una persona (presidente, secretario, tesorero)
- **Estadisticas**: Números de cargos ocupados (no negativos)

### **Agregados**
- **PartidoPolitico**: Agregado raíz que controla:
  - Asignación de cargos (presidente, secretario, tesorero)
  - Actualización de estadísticas
  - Invariantes del dominio

### **Servicios de Dominio**
- **CalculadoraEstadisticas**: Calcula métricas del partido
- **ValidadorPartido**: Valida reglas de negocio complejas

### **Eventos de Dominio**
- **PartidoCreado**: Se dispara al crear un partido
- **CargoAsignado**: Se dispara al asignar un cargo
- **EstadisticaActualizada**: Se dispara al actualizar estadísticas

### **Excepciones de Dominio**
- **PartidoInvalidoException**: Datos inválidos del partido
- **CargoDuplicadoException**: Cargo ya asignado
- **EstadisticaInvalidaException**: Estadísticas inválidas

## 🔒 Principios Aplicados

### **1. Inmutabilidad**
- Los Value Objects son inmutables
- No tienen setters, solo getters
- Validaciones en el constructor

### **2. Encapsulación**
- Las reglas de negocio están encapsuladas
- Los Value Objects validan sus propios datos
- El Agregado controla el acceso a entidades internas

### **3. Lenguaje Ubicuo**
- Nombres que reflejan el dominio de negocio
- Métodos expresivos y claros
- Eventos que comunican cambios significativos

### **4. Inversión de Dependencias**
- El dominio no depende de infraestructura
- Solo interfaces, no implementaciones concretas
- Fácil testing y mantenimiento

## 🧪 Testing

### **Cobertura de Tests**
- **Value Objects**: Tests de validación y inmutabilidad
- **Entidades**: Tests de comportamiento y cambios de estado
- **Agregados**: Tests de invariantes y eventos
- **Servicios**: Tests de lógica de negocio compleja

### **Ejecutar Tests**
```bash
mvn test
```

## 📊 Métricas de Calidad

- **Cobertura**: ≥ 70% en la capa de dominio
- **Complejidad**: Baja (métodos simples y claros)
- **Acoplamiento**: Bajo (dependencias mínimas)
- **Cohesión**: Alta (responsabilidades bien definidas)

## 🚀 Uso del Dominio

### **Crear un Partido**
```java
PartidoPolitico partido = PartidoPoliticoFactory.crearPartido(
    "Partido Liberal", 
    "Libertad y Progreso", 
    "Colombia"
);
```

### **Asignar Cargos**
```java
Persona presidente = PersonaFactory.crearPresidente("Juan Pérez");
partido.asignarPresidente(presidente);
```

### **Actualizar Estadísticas**
```java
Estadisticas stats = new Estadisticas(2, 5, 10, 15, 8);
partido.actualizarEstadisticas(stats);
```

## 🔄 Eventos de Dominio

Los eventos se generan automáticamente y pueden ser consumidos por otras capas:

```java
List<Object> eventos = partido.getEventosDominio();
// Contiene: PartidoCreado, CargoAsignado, EstadisticaActualizada
```

## ⚠️ Consideraciones Importantes

1. **No modificar Value Objects**: Son inmutables por diseño
2. **Validar en constructores**: Los VO deben ser válidos al crearse
3. **Usar Factories**: Para creación compleja de objetos
4. **Manejar excepciones**: Las excepciones de dominio son parte del modelo
5. **Eventos**: Siempre limpiar la lista después de procesarlos

## 📈 Evolución del Dominio

- **Agregar nuevos Value Objects**: Seguir el patrón de inmutabilidad
- **Nuevas reglas de negocio**: Encapsular en servicios de dominio
- **Eventos adicionales**: Reflejar cambios significativos del negocio
- **Validaciones**: Mantener en los constructores de VO




