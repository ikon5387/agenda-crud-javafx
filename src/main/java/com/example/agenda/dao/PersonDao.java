package com.example.agenda.dao;

import com.example.agenda.Db;
import com.example.agenda.model.Person;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase para acceder a los datos de Personas y Teléfonos
 * Proyecto universitario - Agenda CRUD JavaFX
 */
public class PersonDao {

    /**
     * Obtener todas las personas (con filtro opcional por nombre)
     */
    public ObservableList<Person> findAll(String nameLike) throws SQLException {
        String sql = "SELECT p.id, p.nombre, p.direccion FROM Personas p ";
        
        // Agregar filtro si se especifica un nombre
        if (nameLike != null && !nameLike.isBlank()) {
            sql += "WHERE p.nombre LIKE ? ";
        }
        
        sql += "ORDER BY p.id";
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            // Establecer parámetro de búsqueda si existe
            if (nameLike != null && !nameLike.isBlank()) {
                ps.setString(1, "%" + nameLike + "%");
            }
            
            // Ejecutar consulta y procesar resultados
            try (ResultSet rs = ps.executeQuery()) {
                ObservableList<Person> list = FXCollections.observableArrayList();
                while (rs.next()) {
                    Person p = new Person(
                        rs.getInt("id"), 
                        rs.getString("nombre"), 
                        rs.getString("direccion")
                    );
                    // Cargar teléfonos de la persona
                    p.getTelefonos().setAll(loadPhones(con, p.getId()));
                    list.add(p);
                }
                return list;
            }
        }
    }

    /**
     * Cargar teléfonos de una persona específica
     */
    private List<String> loadPhones(Connection con, int personId) throws SQLException {
        String sql = "SELECT telefono FROM Telefonos WHERE personaId = ? ORDER BY id";
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, personId);
            List<String> phones = new ArrayList<>();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    phones.add(rs.getString(1));
                }
            }
            return phones;
        }
    }

    /**
     * Insertar una nueva persona con sus teléfonos
     */
    public Person insert(Person p) throws SQLException {
        String sqlPerson = "INSERT INTO Personas (nombre, direccion) VALUES (?, ?)";
        String sqlPhone = "INSERT INTO Telefonos (personaId, telefono) VALUES (?, ?)";
        
        try (Connection con = Db.getConnection()) {
            con.setAutoCommit(false);
            
            // Insertar persona
            try (PreparedStatement ps = con.prepareStatement(sqlPerson, Statement.RETURN_GENERATED_KEYS)) {
                ps.setString(1, p.getNombre());
                ps.setString(2, p.getDireccion());
                ps.executeUpdate();
                
                // Obtener el ID generado
                try (ResultSet keys = ps.getGeneratedKeys()) {
                    if (keys.next()) {
                        p.setId(keys.getInt(1));
                    }
                }
            }
            
            // Insertar teléfonos
            try (PreparedStatement psPhone = con.prepareStatement(sqlPhone)) {
                for (String telefono : p.getTelefonos()) {
                    psPhone.setInt(1, p.getId());
                    psPhone.setString(2, telefono);
                    psPhone.addBatch();
                }
                psPhone.executeBatch();
            }
            
            con.commit();
            return p;
        }
    }

    /**
     * Actualizar una persona existente
     */
    public void update(Person p) throws SQLException {
        String sqlPerson = "UPDATE Personas SET nombre=?, direccion=? WHERE id=?";
        String sqlDeletePhones = "DELETE FROM Telefonos WHERE personaId=?";
        String sqlInsertPhone = "INSERT INTO Telefonos (personaId, telefono) VALUES (?, ?)";
        
        try (Connection con = Db.getConnection()) {
            con.setAutoCommit(false);
            
            // Actualizar datos de la persona
            try (PreparedStatement ps = con.prepareStatement(sqlPerson)) {
                ps.setString(1, p.getNombre());
                ps.setString(2, p.getDireccion());
                ps.setInt(3, p.getId());
                ps.executeUpdate();
            }
            
            // Eliminar teléfonos existentes
            try (PreparedStatement ps = con.prepareStatement(sqlDeletePhones)) {
                ps.setInt(1, p.getId());
                ps.executeUpdate();
            }
            
            // Insertar nuevos teléfonos
            try (PreparedStatement ps = con.prepareStatement(sqlInsertPhone)) {
                for (String telefono : p.getTelefonos()) {
                    ps.setInt(1, p.getId());
                    ps.setString(2, telefono);
                    ps.addBatch();
                }
                ps.executeBatch();
            }
            
            con.commit();
        }
    }

    /**
     * Eliminar una persona (los teléfonos se eliminan automáticamente por CASCADE)
     */
    public void delete(int personId) throws SQLException {
        String sql = "DELETE FROM Personas WHERE id=?";
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, personId);
            ps.executeUpdate();
        }
    }

    // Métodos adicionales para el controlador

    /**
     * Guardar persona (insertar si es nueva, actualizar si existe)
     */
    public void save(Person p) throws SQLException {
        if (p.getId() == 0) {
            insert(p);
        } else {
            update(p);
        }
    }
    
    /**
     * Obtener todas las personas sin filtro
     */
    public List<Person> findAll() throws SQLException {
        return new ArrayList<>(findAll(null));
    }
    
    /**
     * Buscar personas por nombre
     */
    public List<Person> findByName(String name) throws SQLException {
        return new ArrayList<>(findAll(name));
    }
    
    /**
     * Obtener teléfonos de una persona
     */
    public List<String> getTelefonos(int personId) throws SQLException {
        try (Connection con = Db.getConnection()) {
            return loadPhones(con, personId);
        }
    }
    
    /**
     * Agregar un teléfono a una persona
     */
    public void addTelefono(int personId, String telefono) throws SQLException {
        String sql = "INSERT INTO Telefonos (personaId, telefono) VALUES (?, ?)";
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, personId);
            ps.setString(2, telefono);
            ps.executeUpdate();
        }
    }
    
    /**
     * Eliminar un teléfono específico de una persona
     */
    public void removeTelefono(int personId, String telefono) throws SQLException {
        String sql = "DELETE FROM Telefonos WHERE personaId = ? AND telefono = ?";
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, personId);
            ps.setString(2, telefono);
            ps.executeUpdate();
        }
    }
}
