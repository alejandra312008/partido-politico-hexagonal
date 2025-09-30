# Diagramas UML - PartidoPolítico

## 📊 **DIAGRAMAS DISPONIBLES**

### **1. Diagrama de Clases Principal**
- **Archivo**: `partido-politico-uml.mmd`
- **Formato**: Mermaid
- **Contenido**: Relaciones entre todas las clases del dominio

## 🛠️ **CÓMO USAR LOS DIAGRAMAS**

### **Opción 1: Mermaid Live Editor**
1. Ve a [Mermaid Live Editor](https://mermaid.live/)
2. Copia el contenido del archivo `.mmd`
3. Pega en el editor
4. Descarga como PNG, SVG o PDF

### **Opción 2: VS Code**
1. Instala la extensión "Mermaid Preview"
2. Abre el archivo `.mmd`
3. Usa Ctrl+Shift+P → "Mermaid Preview"
4. Exporta el diagrama

### **Opción 3: GitHub**
1. Sube el archivo a GitHub
2. GitHub renderiza automáticamente los diagramas Mermaid
3. Puedes ver el diagrama directamente en el repositorio

### **Opción 4: Herramientas Online**
- [Draw.io](https://app.diagrams.net/) - Importa Mermaid
- [PlantUML](https://plantuml.com/) - Convierte a PlantUML
- [Lucidchart](https://lucidchart.com/) - Importa y edita

## 📋 **CONTENIDO DEL DIAGRAMA**

### **Entidades Principales:**
- `PartidoPolitico` (Agregado raíz)
- `Persona` (Entidad)

### **Value Objects:**
- `Nombre`, `Eslogan`, `Pais`, `Cargo`, `Estadisticas`
- `PartidoId`, `PersonaId`

### **Servicios de Dominio:**
- `CalculadoraEstadisticas`
- `ValidadorPartido`

### **Eventos de Dominio:**
- `PartidoCreado`, `CargoAsignado`, `EstadisticaActualizada`

### **Excepciones de Dominio:**
- `PartidoInvalidoException`, `CargoDuplicadoException`, `EstadisticaInvalidaException`

### **Factories:**
- `PartidoPoliticoFactory`, `PersonaFactory`

## 🎯 **RELACIONES MOSTRADAS**

- **Composición**: PartidoPolitico contiene Persona
- **Uso**: PartidoPolitico usa Value Objects
- **Eventos**: PartidoPolitico dispara eventos
- **Excepciones**: PartidoPolitico lanza excepciones
- **Servicios**: PartidoPolitico usa servicios de dominio
- **Factories**: Factories crean entidades

## 📝 **NOTAS TÉCNICAS**

- El diagrama está en formato Mermaid
- Es compatible con GitHub, GitLab y muchas herramientas
- Se puede convertir a otros formatos (PNG, SVG, PDF)
- Refleja la arquitectura hexagonal implementada
- Muestra las relaciones del dominio de PartidoPolítico




