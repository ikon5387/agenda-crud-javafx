package com.example.agenda.dao;

import com.example.agenda.Db;
import com.example.agenda.model.Address;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

/**
 * Data Access Object para direcciones
 * Implementa conceptos de POO: Abstracción, Encapsulamiento
 * Patrón: DAO (Data Access Object)
 */
public class AddressDao {

    /**
     * Guardar una nueva dirección
     */
    public Address save(Address address) throws SQLException {
        String sql = "INSERT INTO Direcciones (calle, ciudad, estado, codigoPostal, pais) VALUES (?, ?, ?, ?, ?)";
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
            
            ps.setString(1, address.getStreet());
            ps.setString(2, address.getCity());
            ps.setString(3, address.getState());
            ps.setString(4, address.getZipCode());
            ps.setString(5, address.getCountry());
            
            ps.executeUpdate();
            
            try (ResultSet keys = ps.getGeneratedKeys()) {
                if (keys.next()) {
                    address.setId(keys.getInt(1));
                }
            }
            
            return address;
        }
    }

    /**
     * Actualizar una dirección existente
     */
    public void update(Address address) throws SQLException {
        String sql = "UPDATE Direcciones SET calle=?, ciudad=?, estado=?, codigoPostal=?, pais=? WHERE id=?";
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, address.getStreet());
            ps.setString(2, address.getCity());
            ps.setString(3, address.getState());
            ps.setString(4, address.getZipCode());
            ps.setString(5, address.getCountry());
            ps.setInt(6, address.getId());
            
            ps.executeUpdate();
        }
    }

    /**
     * Eliminar una dirección
     */
    public void delete(int addressId) throws SQLException {
        String sql = "DELETE FROM Direcciones WHERE id=?";
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, addressId);
            ps.executeUpdate();
        }
    }

    /**
     * Obtener dirección por ID
     */
    public Optional<Address> findById(int id) throws SQLException {
        String sql = "SELECT * FROM Direcciones WHERE id=?";
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, id);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToAddress(rs));
                }
            }
        }
        
        return Optional.empty();
    }

    /**
     * Buscar dirección por detalles exactos
     */
    public Optional<Address> findByDetails(String street, String city, String state, String zipCode, String country) throws SQLException {
        String sql = "SELECT * FROM Direcciones WHERE calle=? AND ciudad=? AND estado=? AND codigoPostal=? AND pais=?";
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, street);
            ps.setString(2, city);
            ps.setString(3, state);
            ps.setString(4, zipCode);
            ps.setString(5, country);
            
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return Optional.of(mapResultSetToAddress(rs));
                }
            }
        }
        
        return Optional.empty();
    }

    /**
     * Obtener todas las direcciones
     */
    public List<Address> findAll() throws SQLException {
        String sql = "SELECT * FROM Direcciones ORDER BY id";
        List<Address> addresses = new ArrayList<>();
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            
            while (rs.next()) {
                addresses.add(mapResultSetToAddress(rs));
            }
        }
        
        return addresses;
    }

    /**
     * Buscar direcciones por ciudad
     */
    public List<Address> findByCity(String city) throws SQLException {
        String sql = "SELECT * FROM Direcciones WHERE ciudad LIKE ? ORDER BY id";
        List<Address> addresses = new ArrayList<>();
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setString(1, "%" + city + "%");
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    addresses.add(mapResultSetToAddress(rs));
                }
            }
        }
        
        return addresses;
    }

    /**
     * Obtener direcciones de una persona específica
     */
    public List<Address> findByPersonId(int personId) throws SQLException {
        String sql = """
            SELECT d.* FROM Direcciones d
            INNER JOIN PersonaDirecciones pd ON d.id = pd.direccionId
            WHERE pd.personaId = ?
            ORDER BY d.id
        """;
        List<Address> addresses = new ArrayList<>();
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, personId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    addresses.add(mapResultSetToAddress(rs));
                }
            }
        }
        
        return addresses;
    }

    /**
     * Obtener personas que comparten una dirección
     */
    public List<Integer> getPersonIdsByAddressId(int addressId) throws SQLException {
        String sql = "SELECT personaId FROM PersonaDirecciones WHERE direccionId = ?";
        List<Integer> personIds = new ArrayList<>();
        
        try (Connection con = Db.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {
            
            ps.setInt(1, addressId);
            
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) {
                    personIds.add(rs.getInt("personaId"));
                }
            }
        }
        
        return personIds;
    }

    /**
     * Mapear ResultSet a objeto Address
     */
    private Address mapResultSetToAddress(ResultSet rs) throws SQLException {
        return new Address(
            rs.getInt("id"),
            rs.getString("calle"),
            rs.getString("ciudad"),
            rs.getString("estado"),
            rs.getString("codigoPostal"),
            rs.getString("pais")
        );
    }
}
