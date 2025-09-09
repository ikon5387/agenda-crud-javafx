package com.example.agenda.dao;

import com.example.agenda.Db;
import com.example.agenda.model.Person;
import com.example.agenda.model.Address;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Data Access Object para personas
 * Implementa conceptos de POO: Abstracción, Encapsulamiento
 * Patrón: DAO (Data Access Object)
 */
public class PersonDao {

    /**
     * Obtener todas las personas (con filtro opcional por nombre)
     */
    public List<Person> findAll(String nameLike) throws SQLException {
        String sql = "SELECT p.id, p.nombre, p.email FROM Personas p ";
        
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
                List<Person> list = new ArrayList<>();
                while (rs.next()) {
                    Person p = new Person(
                        rs.getInt("id"), 
                        rs.getString("nombre"), 
                        rs.getString("email")
                    );
                    // Cargar teléfonos y direcciones de la persona
                    p.getTelefonos().addAll(loadPhones(con, p.getId()));
                    p.getDirecciones().addAll(loadAddresses(con, p.getId()));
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
     * Cargar direcciones de una persona específica
     */
    private List<Address> loadAddresses(Connection con, int personId) throws SQLException {
        String sql = """
            SELECT d.id, d.calle, d.ciudad, d.estado, d.codigoPostal, d.pais
            FROM Direcciones d
            INNER JOIN PersonaDirecciones pd ON d.id = pd.direccionId
            WHERE pd.personaId = ?
            ORDER BY d.id
        """;
        try (PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, personId);
            List<Address> addresses = new ArrayList<>();
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    addresses.add(new Address(
                        rs.getInt("id"),
                        rs.getString("calle"),
                        rs.getString("ciudad"),
                        rs.getString("estado"),
                        rs.getString("codigoPostal"),
                        rs.getString("pais")
                    ));
                }
            }
            return addresses;
        }
    }

    /**
     * Insertar una nueva persona
     */
    public Person insert(Person p) throws SQLException {
        String sqlPerson = "INSERT INTO Personas (nombre, email) VALUES (?, ?)";
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sqlPerson, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getEmail());
            ps.executeUpdate();
            
            // Obtener el ID generado
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    p.setId(keys.getInt(1));
                }
            }
            
            return p;
        }
    }

    /**
     * Guardar persona (insertar si es nueva, actualizar si existe)
     */
    public Person save(Person p) throws SQLException {
        if (p.getId() == 0) {
            return insert(p);
        } else {
            update(p);
            return p;
        }
    }

    /**
     * Actualizar una persona existente
     */
    public Person update(Person p) throws SQLException {
        String sqlPerson = "UPDATE Personas SET nombre=?, email=? WHERE id=?";
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sqlPerson)) {
            
            ps.setString(1, p.getNombre());
            ps.setString(2, p.getEmail());
            ps.setInt(3, p.getId());
            ps.executeUpdate();
            
            return p;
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

    /**
     * Obtener todas las personas sin filtro
     */
    public List<Person> findAll() throws SQLException {
        return findAll(null);
    }
    
    /**
     * Buscar personas por nombre
     */
    public List<Person> findByName(String name) throws SQLException {
        return findAll(name);
    }

    /**
     * Buscar persona por email
     */
    public Optional<Person> findByEmail(String email) throws SQLException {
        String sql = "SELECT * FROM Personas WHERE email = ?";
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, email);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Person p = new Person(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("email")
                    );
                    p.getTelefonos().addAll(loadPhones(con, p.getId()));
                    p.getDirecciones().addAll(loadAddresses(con, p.getId()));
                    return Optional.of(p);
                }
            }
        }
        
        return Optional.empty();
    }

    /**
     * Obtener persona por ID
     */
    public Optional<Person> findById(int id) throws SQLException {
        String sql = "SELECT * FROM Personas WHERE id = ?";
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    Person p = new Person(
                        rs.getInt("id"),
                        rs.getString("nombre"),
                        rs.getString("email")
                    );
                    p.getTelefonos().addAll(loadPhones(con, p.getId()));
                    p.getDirecciones().addAll(loadAddresses(con, p.getId()));
                    return Optional.of(p);
                }
            }
        }
        
        return Optional.empty();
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

    /**
     * Vincular una persona con una dirección
     */
    public void linkPersonToAddress(int personId, int addressId) throws SQLException {
        String sql = "INSERT INTO PersonaDirecciones (personaId, direccionId) VALUES (?, ?)";
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, personId);
            ps.setInt(2, addressId);
            ps.executeUpdate();
        }
    }

    /**
     * Desvincular una persona de una dirección
     */
    public void unlinkPersonFromAddress(int personId, int addressId) throws SQLException {
        String sql = "DELETE FROM PersonaDirecciones WHERE personaId = ? AND direccionId = ?";
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, personId);
            ps.setInt(2, addressId);
            ps.executeUpdate();
        }
    }

    /**
     * Desvincular todas las direcciones de una persona
     */
    public void unlinkAllAddressesFromPerson(int personId) throws SQLException {
        String sql = "DELETE FROM PersonaDirecciones WHERE personaId = ?";
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            ps.setInt(1, personId);
            ps.executeUpdate();
        }
    }
}
