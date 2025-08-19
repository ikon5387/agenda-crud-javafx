# Agenda CRUD JavaFX (Personas + Teléfonos)

Aplicación de agenda completa desarrollada con JavaFX que permite gestionar personas y sus números de teléfono. Incluye funcionalidades CRUD completas (Crear, Leer, Actualizar, Eliminar) con una interfaz gráfica moderna.

## 🚀 Características

- ✅ **CRUD completo** de personas
- ✅ **Gestión de teléfonos** múltiples por persona
- ✅ **Búsqueda en tiempo real** por nombre
- ✅ **Interfaz gráfica moderna** con JavaFX
- ✅ **Base de datos H2** en memoria (fácil de usar)
- ✅ **Soporte para MariaDB/MySQL** (configurable)
- ✅ **Validación de datos** en el frontend
- ✅ **Confirmaciones** para operaciones destructivas

## 🛠️ Tecnologías

- **Java 17+**
- **JavaFX 21**
- **Maven 3.9+**
- **H2 Database** (por defecto)
- **MariaDB/MySQL** (opcional)

## 📋 Requisitos

- JDK 17 o superior
- Maven 3.9 o superior
- Git (para clonar el repositorio)

## 🚀 Instalación y Ejecución

### 1. Clonar el repositorio
```bash
git clone <tu-repositorio-url>
cd agenda-crud-javafx
```

### 2. Ejecutar la aplicación
```bash
# Compilar y ejecutar
mvn clean javafx:run
```

### 3. Ejecutar pruebas (opcional)
```bash
mvn test
```

## 🎯 Uso de la Aplicación

### Crear una nueva persona:
1. Haz clic en **"Nuevo"**
2. Llena los campos **"Nombre"** y **"Dirección"**
3. Haz clic en **"Guardar"**

### Editar una persona:
1. Selecciona la persona en la tabla
2. Modifica los campos en el panel derecho
3. Haz clic en **"Guardar"**

### Agregar teléfonos:
1. Selecciona una persona
2. Escribe el número en el campo **"Agregar teléfono"**
3. Haz clic en **"Añadir"**

### Buscar personas:
- Escribe en el campo **"Buscar"** para filtrar por nombre

### Eliminar:
1. Selecciona la persona
2. Haz clic en **"Eliminar"**
3. Confirma la acción

## ⚙️ Configuración de Base de Datos

### H2 (Recomendado para desarrollo)
La aplicación viene configurada por defecto con H2 en memoria. No requiere configuración adicional.

### MariaDB/MySQL (Para producción)
1. Edita `src/main/resources/com/example/agenda/db.properties`
2. Descomenta las líneas de MariaDB
3. Ajusta las credenciales según tu configuración
4. Ejecuta los scripts SQL en tu servidor:
   - `src/main/resources/com/example/agenda/schema.sql`
   - `src/main/resources/com/example/agenda/data.sql` (opcional)

## 📁 Estructura del Proyecto

```
agenda-crud-javafx/
├── src/
│   ├── main/
│   │   ├── java/com/example/agenda/
│   │   │   ├── App.java                 # Punto de entrada
│   │   │   ├── MainController.java      # Controlador principal
│   │   │   ├── Db.java                  # Configuración de BD
│   │   │   ├── dao/
│   │   │   │   └── PersonDao.java       # Acceso a datos
│   │   │   └── model/
│   │   │       └── Person.java          # Modelo de datos
│   │   └── resources/com/example/agenda/
│   │       ├── main-view.fxml           # Interfaz gráfica
│   │       ├── db.properties            # Configuración BD
│   │       ├── schema.sql               # Esquema de BD
│   │       └── data.sql                 # Datos de ejemplo
├── pom.xml                              # Configuración Maven
└── README.md                            # Este archivo
```

## 🔧 Desarrollo

### Compilar
```bash
mvn clean compile
```

### Ejecutar pruebas
```bash
mvn test
```

### Verificar conexión a BD
```bash
mvn exec:java -Dexec.mainClass="com.example.agenda.AgendaDB"
```

## 📝 Licencia

Este proyecto está bajo la Licencia MIT. Ver el archivo LICENSE para más detalles.

## 🤝 Contribuciones

Las contribuciones son bienvenidas. Por favor:

1. Fork el proyecto
2. Crea una rama para tu feature (`git checkout -b feature/AmazingFeature`)
3. Commit tus cambios (`git commit -m 'Add some AmazingFeature'`)
4. Push a la rama (`git push origin feature/AmazingFeature`)
5. Abre un Pull Request

## 📞 Soporte

Si tienes problemas o preguntas:

1. Revisa los issues existentes
2. Crea un nuevo issue con detalles del problema
3. Incluye información sobre tu sistema operativo y versión de Java

---

**¡Disfruta usando tu agenda personal!** 🎉
