# Agenda CRUD JavaFX - Proyecto Universitario

Programa en Java con JavaFX para gestionar personas y sus teléfonos. Implementa operaciones CRUD (Crear, Leer, Actualizar, Eliminar) con interfaz gráfica.

## 📋 Requisitos del Proyecto

- ✅ **CRUD completo** de personas (altas, bajas, modificaciones)
- ✅ **Gestión de teléfonos** múltiples por persona
- ✅ **Interfaz JavaFX** para el usuario
- ✅ **Base de datos MySQL/MariaDB** 
- ✅ **Pruebas unitarias** con JUnit
- ✅ **Conexión JDBC** a la base de datos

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
- **Agregar** nueva persona
- **Editar** persona existente  
- **Eliminar** persona
- **Buscar** por nombre
- **Listar** todas las personas

### Gestión de Teléfonos
- **Agregar** teléfonos a una persona
- **Eliminar** teléfonos de una persona
- **Ver** todos los teléfonos de una persona

## 📁 Estructura del Proyecto

```
src/
├── main/java/com/example/agenda/
│   ├── App.java                    # Aplicación principal
│   ├── MainController.java         # Controlador de la interfaz
│   ├── Db.java                     # Conexión a base de datos
│   ├── PersonDao.java              # Acceso a datos
│   └── Person.java                 # Modelo de datos
├── main/resources/
│   ├── main-view.fxml              # Interfaz gráfica
│   ├── db.properties               # Configuración BD
│   └── schema.sql                  # Esquema de BD
└── test/java/                      # Pruebas unitarias
```

## 🧪 Pruebas

El proyecto incluye pruebas unitarias para:
- Conexión a base de datos
- Operaciones CRUD de personas
- Gestión de teléfonos

```bash
mvn test
```

## 📝 Notas del Estudiante

Este proyecto fue desarrollado como tarea universitaria para demostrar:
- Uso de JavaFX para interfaces gráficas
- Conexión JDBC a bases de datos
- Implementación de operaciones CRUD
- Pruebas unitarias con JUnit
- Gestión de proyectos con Maven

---

**Desarrollado por:** [Tu Nombre]  
**Materia:** Programación Avanzada  
**Fecha:** Agosto 2024
