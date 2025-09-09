# Agenda CRUD JavaFX - Proyecto Universitario Mejorado

Programa en Java con JavaFX para gestionar personas, sus teléfonos y múltiples direcciones. Implementa operaciones CRUD (Crear, Leer, Actualizar, Eliminar) con interfaz gráfica y arquitectura mejorada siguiendo principios de Programación Orientada a Objetos.

## 📋 Requisitos del Proyecto

- ✅ **CRUD completo** de personas (altas, bajas, modificaciones)
- ✅ **Gestión de teléfonos** múltiples por persona
- ✅ **Gestión de direcciones** múltiples por persona
- ✅ **Direcciones compartidas** entre personas
- ✅ **Interfaz JavaFX** mejorada para el usuario
- ✅ **Base de datos MySQL/MariaDB** con esquema optimizado
- ✅ **Pruebas unitarias y de integración** con JUnit 5
- ✅ **Conexión JDBC** a la base de datos
- ✅ **Arquitectura en capas** (Modelo, Servicio, DAO, Vista)
- ✅ **Validaciones robustas** de datos
- ✅ **Manejo de excepciones** centralizado

## 🛠️ Tecnologías Utilizadas

- **Java 17**
- **JavaFX 21** (interfaz gráfica)
- **MariaDB/MySQL** (base de datos)
- **JUnit 5** (pruebas)
- **Maven** (gestión de dependencias)

## 🚀 Instalación y Configuración

### 1. Configurar Base de Datos MariaDB

```sql
-- Crear base de datos
CREATE DATABASE agenda;

-- Crear usuario
CREATE USER 'usuario1'@'localhost' IDENTIFIED BY 'superpassword';
GRANT ALL PRIVILEGES ON agenda.* TO 'usuario1'@'localhost';
FLUSH PRIVILEGES;

-- Crear tablas
USE agenda;

CREATE TABLE Personas (
    id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    direccion VARCHAR(200)
);

CREATE TABLE Telefonos (
    id INT AUTO_INCREMENT PRIMARY KEY,
    personaId INT NOT NULL,
    telefono VARCHAR(20) NOT NULL,
    FOREIGN KEY (personaId) REFERENCES Personas(id)
    ON DELETE CASCADE
    ON UPDATE CASCADE
);

-- Datos de prueba
INSERT INTO Personas (nombre, direccion) VALUES ('John Doe', 'Calle Falsa 123');
INSERT INTO Telefonos (personaId, telefono) VALUES (1, '555-7654321');
INSERT INTO Telefonos (personaId, telefono) VALUES (1, '666-1234567');
```

### 2. Ejecutar la Aplicación

```bash
# Compilar y ejecutar
mvn clean javafx:run

# Ejecutar pruebas
mvn test

# Probar conexión a BD
mvn exec:java -Dexec.mainClass="com.example.agenda.AgendaDB"
```

## 🎯 Funcionalidades

### Gestión de Personas
- **Agregar** nueva persona con validación de email único
- **Editar** persona existente con validaciones
- **Eliminar** persona con confirmación
- **Buscar** por nombre con filtrado en tiempo real
- **Listar** todas las personas con contadores

### Gestión de Teléfonos
- **Agregar** múltiples teléfonos a una persona
- **Eliminar** teléfonos específicos de una persona
- **Ver** todos los teléfonos de una persona
- **Validación** de formato de teléfono

### Gestión de Direcciones (NUEVO)
- **Agregar** múltiples direcciones a una persona
- **Compartir** direcciones entre diferentes personas
- **Eliminar** direcciones específicas
- **Validación** de datos de dirección (calle y ciudad obligatorias)
- **Formateo** automático de dirección completa

## 📁 Estructura del Proyecto Mejorada

```
src/
├── main/java/com/example/agenda/
│   ├── App.java                    # Aplicación principal
│   ├── MainController.java         # Controlador de la interfaz
│   ├── Db.java                     # Conexión a base de datos
│   ├── model/                      # Modelos de datos
│   │   ├── Person.java             # Modelo de persona
│   │   └── Address.java            # Modelo de dirección
│   ├── service/                    # Capa de servicios
│   │   └── PersonService.java      # Lógica de negocio
│   ├── dao/                        # Capa de acceso a datos
│   │   ├── PersonDao.java          # DAO de personas
│   │   └── AddressDao.java         # DAO de direcciones
│   └── exception/                  # Excepciones personalizadas
│       └── ServiceException.java   # Excepción de servicio
├── main/resources/
│   ├── main-view.fxml              # Interfaz gráfica mejorada
│   ├── db.properties               # Configuración BD
│   ├── schema.sql                  # Esquema de BD actualizado
│   └── data.sql                    # Datos de prueba
└── test/java/                      # Pruebas unitarias y de integración
    ├── com/example/agenda/
    │   ├── DbTest.java             # Pruebas de conexión
    │   ├── model/
    │   │   └── AddressTest.java    # Pruebas del modelo Address
    │   ├── service/
    │   │   └── PersonServiceTest.java # Pruebas del servicio
    │   └── dao/
    │       └── PersonDaoTest.java  # Pruebas del DAO
```

## 🧪 Pruebas

El proyecto incluye pruebas unitarias y de integración para:
- Conexión a base de datos
- Operaciones CRUD de personas
- Gestión de teléfonos
- Gestión de direcciones
- Validaciones de datos
- Servicios de negocio
- Modelos de datos

```bash
# Ejecutar todas las pruebas
mvn test

# Ejecutar pruebas específicas
mvn test -Dtest=PersonServiceTest
mvn test -Dtest=AddressTest
```

## 🏗️ Arquitectura del Proyecto

### Patrones de Diseño Implementados:
- **DAO (Data Access Object)**: Para acceso a datos
- **Service Layer**: Para lógica de negocio
- **MVC (Model-View-Controller)**: Para separación de responsabilidades
- **Repository Pattern**: Para abstracción de persistencia

### Principios SOLID Aplicados:
- **Single Responsibility**: Cada clase tiene una responsabilidad específica
- **Open/Closed**: Extensible sin modificar código existente
- **Liskov Substitution**: Uso correcto de herencia
- **Interface Segregation**: Interfaces específicas y cohesivas
- **Dependency Inversion**: Dependencias hacia abstracciones

## 📚 Conceptos de POO Implementados

Para una explicación detallada de los conceptos de Programación Orientada a Objetos aplicados en este proyecto, consulta el archivo [CONCEPTOS_OOP.md](CONCEPTOS_OOP.md).

### Conceptos Principales:
- ✅ **Clase**: Definición de modelos de datos y servicios
- ✅ **Objeto**: Instancias de personas, direcciones y servicios
- ✅ **Abstracción**: Ocultación de complejidad en servicios
- ✅ **Encapsulamiento**: Control de acceso a datos privados
- ✅ **Herencia**: Excepciones personalizadas
- ✅ **Polimorfismo**: Manejo uniforme de diferentes tipos

## 🚀 Mejoras Implementadas

### Comparación con la Versión Original:

| Aspecto | Versión Original | Versión Mejorada |
|---------|------------------|------------------|
| **Arquitectura** | Monolítica | En capas (MVC + Service + DAO) |
| **Direcciones** | Una por persona | Múltiples y compartidas |
| **Validaciones** | Básicas | Robustas con mensajes específicos |
| **Pruebas** | Limitadas | Cobertura completa |
| **Manejo de errores** | Básico | Centralizado con excepciones |
| **Base de datos** | Esquema simple | Normalizado con relaciones |
| **Interfaz** | Básica | Mejorada con validaciones visuales |

## 📝 Notas del Estudiante

Este proyecto fue desarrollado y mejorado como tarea universitaria para demostrar:
- Uso avanzado de JavaFX para interfaces gráficas
- Conexión JDBC a bases de datos con transacciones
- Implementación completa de operaciones CRUD
- Pruebas unitarias y de integración con JUnit 5
- Gestión de proyectos con Maven
- Aplicación de principios de POO y patrones de diseño
- Arquitectura en capas y separación de responsabilidades
- Gestión de múltiples direcciones y relaciones complejas

---

**Desarrollado por:** [Tu Nombre]  
**Materia:** Programación Avanzada  
**Fecha:** Diciembre 2024  
**Versión:** 2.0 - Mejorada con POO
