package com.example.agenda.dao;

import com.example.agenda.Db;
import com.example.agenda.model.Person;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.AfterEach;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.Statement;
import java.util.List;

/**
 * Pruebas unitarias para PersonDao
 * Proyecto universitario - Agenda CRUD JavaFX
 */
public class PersonDaoTest {

    private PersonDao personDao;

    @BeforeEach
    void setUp() {
        // Activar modo de pruebas y configurar base de datos
        Db.setTestMode(true);
        personDao = new PersonDao();
        
        // Crear tablas de prueba
        createTestTables();
    }

    @AfterEach
    void tearDown() {
        // Limpiar tablas después de cada prueba
        dropTestTables();
    }

    /**
     * Crear tablas de prueba en H2
     */
    private void createTestTables() {
        try (Connection conn = Db.getConnection();
             Statement stmt = conn.createStatement()) {
            
            // Crear tabla Personas
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS Personas (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    nombre VARCHAR(100) NOT NULL,
                    direccion VARCHAR(200)
                )
            """);
            
            // Crear tabla Telefonos
            stmt.execute("""
                CREATE TABLE IF NOT EXISTS Telefonos (
                    id INT AUTO_INCREMENT PRIMARY KEY,
                    personaId INT NOT NULL,
                    telefono VARCHAR(20) NOT NULL,
                    FOREIGN KEY (personaId) REFERENCES Personas(id)
                    ON DELETE CASCADE
                    ON UPDATE CASCADE
                )
            """);
            
        } catch (Exception e) {
            fail("Error creando tablas de prueba: " + e.getMessage());
        }
    }

    /**
     * Eliminar tablas de prueba
     */
    private void dropTestTables() {
        try (Connection conn = Db.getConnection();
             Statement stmt = conn.createStatement()) {
            
            stmt.execute("DROP TABLE IF EXISTS Telefonos");
            stmt.execute("DROP TABLE IF EXISTS Personas");
            
        } catch (Exception e) {
            // Ignorar errores al limpiar
        }
    }

    @Test
    void testInsertPerson() {
        // Probar inserción de una nueva persona
        assertDoesNotThrow(() -> {
            Person person = new Person();
            person.setNombre("Juan Pérez");
            person.setDireccion("Calle 123");
            person.getTelefonos().add("555-1234");
            person.getTelefonos().add("555-5678");
            
            Person savedPerson = personDao.insert(person);
            
            assertNotNull(savedPerson);
            assertTrue(savedPerson.getId() > 0);
            assertEquals("Juan Pérez", savedPerson.getNombre());
            assertEquals("Calle 123", savedPerson.getDireccion());
            assertEquals(2, savedPerson.getTelefonos().size());
        });
    }

    @Test
    void testFindAllPersons() {
        // Probar obtener todas las personas
        assertDoesNotThrow(() -> {
            // Insertar persona de prueba
            Person person = new Person();
            person.setNombre("María García");
            person.setDireccion("Avenida 456");
            personDao.insert(person);
            
            // Buscar todas las personas
            List<Person> persons = personDao.findAll();
            
            assertNotNull(persons);
            assertFalse(persons.isEmpty());
            assertTrue(persons.stream().anyMatch(p -> "María García".equals(p.getNombre())));
        });
    }

    @Test
    void testFindByName() {
        // Probar búsqueda por nombre
        assertDoesNotThrow(() -> {
            // Insertar personas de prueba
            Person person1 = new Person();
            person1.setNombre("Ana López");
            person1.setDireccion("Calle A");
            personDao.insert(person1);
            
            Person person2 = new Person();
            person2.setNombre("Carlos Ruiz");
            person2.setDireccion("Calle B");
            personDao.insert(person2);
            
            // Buscar por nombre
            List<Person> results = personDao.findByName("Ana");
            
            assertNotNull(results);
            assertFalse(results.isEmpty());
            assertTrue(results.stream().allMatch(p -> p.getNombre().contains("Ana")));
        });
    }

    @Test
    void testAddTelefono() {
        // Probar agregar teléfono a una persona
        assertDoesNotThrow(() -> {
            // Crear persona
            Person person = new Person();
            person.setNombre("Pedro Sánchez");
            person.setDireccion("Calle C");
            Person savedPerson = personDao.insert(person);
            
            // Agregar teléfono
            personDao.addTelefono(savedPerson.getId(), "555-9999");
            
            // Verificar que se agregó
            List<String> telefonos = personDao.getTelefonos(savedPerson.getId());
            assertTrue(telefonos.contains("555-9999"));
        });
    }

    @Test
    void testDeletePerson() {
        // Probar eliminar persona
        assertDoesNotThrow(() -> {
            // Crear persona
            Person person = new Person();
            person.setNombre("Elena Torres");
            person.setDireccion("Calle D");
            Person savedPerson = personDao.insert(person);
            
            // Eliminar persona
            personDao.delete(savedPerson.getId());
            
            // Verificar que se eliminó
            List<Person> persons = personDao.findAll();
            assertTrue(persons.stream().noneMatch(p -> p.getId() == savedPerson.getId()));
        });
    }
} 