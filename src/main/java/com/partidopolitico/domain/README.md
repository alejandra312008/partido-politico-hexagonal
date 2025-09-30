# Capa de Dominio - Partido Político

## 🎯 Propósito

La capa de dominio contiene la lógica de negocio pura, sin dependencias externas. Es la parte más estable del sistema.

## 📁 Estructura

```
domain/
├── entities/             # Entidades del dominio
│   ├── PartidoPolitico.java
│   └── Persona.java
├── valueobjects/         # Value Objects inmutables
│   ├── Nombre.java
│   ├── Eslogan.java
│   ├── Pais.java
│   ├── Cargo.java
│   └── Estadisticas.java
├── aggregates/           # Agregados y sus raíces
│   └── PartidoPoliticoAggregate.java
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

## 🔒 Principios

- **Sin dependencias externas**: No depende de frameworks
- **Inmutable**: Los Value Objects son inmutables
- **Encapsulación**: Las reglas de negocio están encapsuladas
- **Lenguaje Ubicuo**: Nombres que reflejan el dominio
