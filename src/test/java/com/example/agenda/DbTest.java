package com.example.agenda;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

import java.sql.Connection;
import java.sql.SQLException;

/**
 * Pruebas unitarias para la clase Db
 * Proyecto universitario - Agenda CRUD JavaFX
 */
public class DbTest {

    @BeforeEach
    void setUp() {
        // Activar modo de pruebas (usa H2 en lugar de MariaDB)
        Db.setTestMode(true);
    }

    @Test
    void testDatabaseConnection() {
        // Probar que se puede establecer conexión a la base de datos
        assertDoesNotThrow(() -> {
            try (Connection conn = Db.getConnection()) {
                assertNotNull(conn);
                assertFalse(conn.isClosed());
            }
        });
    }

    @Test
    void testConnectionProperties() {
        // Probar que la conexión tiene las propiedades correctas
        assertDoesNotThrow(() -> {
            try (Connection conn = Db.getConnection()) {
                assertNotNull(conn);
                // Verificar que es una conexión válida
                assertTrue(conn.isValid(5));
            }
        });
    }
} 