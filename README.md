# Partido Político - Arquitectura Hexagonal

## 📋 Descripción del Proyecto

Este proyecto implementa un sistema de gestión de partidos políticos utilizando **Domain-Driven Design (DDD)** y **Arquitectura Hexagonal (Ports & Adapters)**.

## 🏗️ Arquitectura

### Estructura de Paquetes

```
src/main/java/com/partidopolitico/
├── domain/                    # Capa de Dominio (más interna)
│   ├── entities/             # Entidades del dominio
│   ├── valueobjects/         # Value Objects inmutables
│   ├── aggregates/           # Agregados y sus raíces
│   ├── services/             # Servicios de Dominio
│   ├── events/               # Eventos de Dominio
│   ├── exceptions/           # Excepciones de Dominio
│   └── factories/            # Factories para creación
├── application/              # Capa de Aplicación
│   ├── ports/               # Puertos (interfaces)
│   │   ├── in/              # Puertos de Entrada (IN)
│   │   └── out/             # Puertos de Salida (OUT)
│   └── services/            # Casos de Uso
├── infrastructure/           # Capa de Infraestructura
│   ├── adapters/            # Adaptadores
│   │   ├── in/              # Adaptadores de Entrada
│   │   └── out/             # Adaptadores de Salida
│   └── mappers/             # Mappers (ACL)
└── shared/                  # Utilidades compartidas
    └── validators/           # Validadores comunes
```

## 🎯 Dominio: Partido Político

### Entidades Principales
- **PartidoPolitico**: Entidad raíz del agregado
- **Persona**: Representa a presidente, secretario, tesorero

### Value Objects
- **Nombre**: Nombre del partido
- **Eslogan**: Eslogan del partido
- **Pais**: País del partido
- **Cargo**: Cargo de una persona (presidente, secretario, tesorero)
- **Estadisticas**: Números de cargos ocupados

### Agregados
- **PartidoPolitico**: Agregado raíz que controla la consistencia

## 🚀 Cómo Ejecutar

```bash
# Compilar el proyecto
mvn compile

# Ejecutar tests
mvn test

# Generar reporte de cobertura
mvn jacoco:report
```

## 📚 Conceptos Aplicados

- **Domain-Driven Design (DDD)**
- **Arquitectura Hexagonal**
- **Inversión de Dependencias**
- **Lenguaje Ubicuo**
- **Patrones de Diseño**: Factory, Strategy, Repository, Specification

## 👥 Autores

- [Tu nombre]
- [Nombre del compañero]

