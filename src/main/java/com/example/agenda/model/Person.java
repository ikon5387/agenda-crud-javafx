package com.example.agenda.model;

import javafx.beans.property.*;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import java.util.Objects;

/**
 * Modelo de datos para personas
 * Implementa conceptos de POO: Encapsulamiento, Abstracción, Composición
 */
public class Person {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty nombre = new SimpleStringProperty();
    private final StringProperty email = new SimpleStringProperty();
    private final ObservableList<String> telefonos = FXCollections.observableArrayList();
    private final ObservableList<Address> direcciones = FXCollections.observableArrayList();

    // Constructores
    public Person() {}

    public Person(int id, String nombre, String email) {
        setId(id);
        setNombre(nombre);
        setEmail(email);
    }

    public Person(String nombre, String email) {
        setNombre(nombre);
        setEmail(email);
    }

    // Getters y Setters con JavaFX Properties
    public int getId() { return id.get(); }
    public void setId(int value) { id.set(value); }
    public IntegerProperty idProperty() { return id; }

    public String getNombre() { return nombre.get(); }
    public void setNombre(String value) { nombre.set(value); }
    public StringProperty nombreProperty() { return nombre; }

    public String getEmail() { return email.get(); }
    public void setEmail(String value) { email.set(value); }
    public StringProperty emailProperty() { return email; }

    // Gestión de teléfonos
    public ObservableList<String> getTelefonos() { return telefonos; }
    public int getNumTelefonos() { return telefonos.size(); }
    
    public void addTelefono(String telefono) {
        if (telefono != null && !telefono.trim().isEmpty() && !telefonos.contains(telefono)) {
            telefonos.add(telefono);
        }
    }
    
    public void removeTelefono(String telefono) {
        telefonos.remove(telefono);
    }

    // Gestión de direcciones
    public ObservableList<Address> getDirecciones() { return direcciones; }
    public int getNumDirecciones() { return direcciones.size(); }
    
    public void addDireccion(Address direccion) {
        if (direccion != null && !direcciones.contains(direccion)) {
            direcciones.add(direccion);
        }
    }
    
    public void removeDireccion(Address direccion) {
        direcciones.remove(direccion);
    }

    /**
     * Obtiene la dirección principal (primera en la lista)
     */
    public Address getDireccionPrincipal() {
        return direcciones.isEmpty() ? null : direcciones.get(0);
    }

    /**
     * Valida que la persona tenga datos mínimos requeridos
     */
    public boolean isValid() {
        return getNombre() != null && !getNombre().trim().isEmpty();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Person person = (Person) o;
        return Objects.equals(getNombre(), person.getNombre()) &&
               Objects.equals(getEmail(), person.getEmail());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getNombre(), getEmail());
    }

    @Override
    public String toString() {
        return getNombre() + (getEmail() != null && !getEmail().isEmpty() ? " (" + getEmail() + ")" : "");
    }
}
