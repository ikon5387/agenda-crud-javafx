package com.example.agenda;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;

/**
 * Clase para manejar la conexión a la base de datos
 * Proyecto universitario - Agenda CRUD JavaFX
 */
public class Db {
    private static final Properties props = new Properties();
    private static boolean testMode = false;

    // Cargar configuración al iniciar
    static {
        try (InputStream in = Db.class.getResourceAsStream("db.properties")) {
            if (in != null) {
                props.load(in);
            } else {
                throw new RuntimeException("No se encontró db.properties");
            }
        } catch (Exception e) {
            throw new RuntimeException("Error cargando db.properties", e);
        }
    }

    /**
     * Activar modo de pruebas (usa H2 en lugar de MariaDB)
     */
    public static void setTestMode(boolean enabled) {
        testMode = enabled;
    }

    /**
     * Obtener conexión a la base de datos
     */
    public static Connection getConnection() throws SQLException {
        String prefix = testMode ? "test." : "";
        String url = props.getProperty(prefix + "db.url");
        String user = props.getProperty(prefix + "db.user");
        String password = props.getProperty(prefix + "db.password");
        String driver = props.getProperty(prefix + "db.driver");

        // Cargar el driver JDBC
        try {
            Class.forName(driver);
        } catch (ClassNotFoundException e) {
            throw new SQLException("No se pudo cargar el driver JDBC: " + driver, e);
        }
        
        // Crear y retornar la conexión
        return DriverManager.getConnection(url, user, password);
    }
}
