package com.example.agenda.model;

import javafx.beans.property.*;
import java.util.Objects;

/**
 * Modelo de datos para direcciones
 * Implementa conceptos de POO: Encapsulamiento, Abstracción
 */
public class Address {
    private final IntegerProperty id = new SimpleIntegerProperty();
    private final StringProperty street = new SimpleStringProperty();
    private final StringProperty city = new SimpleStringProperty();
    private final StringProperty state = new SimpleStringProperty();
    private final StringProperty zipCode = new SimpleStringProperty();
    private final StringProperty country = new SimpleStringProperty();

    // Constructores
    public Address() {}

    public Address(int id, String street, String city, String state, String zipCode, String country) {
        setId(id);
        setStreet(street);
        setCity(city);
        setState(state);
        setZipCode(zipCode);
        setCountry(country);
    }

    public Address(String street, String city, String state, String zipCode, String country) {
        setStreet(street);
        setCity(city);
        setState(state);
        setZipCode(zipCode);
        setCountry(country);
    }

    // Getters y Setters con JavaFX Properties
    public int getId() { return id.get(); }
    public void setId(int value) { id.set(value); }
    public IntegerProperty idProperty() { return id; }

    public String getStreet() { return street.get(); }
    public void setStreet(String value) { street.set(value); }
    public StringProperty streetProperty() { return street; }

    public String getCity() { return city.get(); }
    public void setCity(String value) { city.set(value); }
    public StringProperty cityProperty() { return city; }

    public String getState() { return state.get(); }
    public void setState(String value) { state.set(value); }
    public StringProperty stateProperty() { return state; }

    public String getZipCode() { return zipCode.get(); }
    public void setZipCode(String value) { zipCode.set(value); }
    public StringProperty zipCodeProperty() { return zipCode; }

    public String getCountry() { return country.get(); }
    public void setCountry(String value) { country.set(value); }
    public StringProperty countryProperty() { return country; }

    /**
     * Obtiene la dirección completa formateada
     */
    public String getFullAddress() {
        StringBuilder sb = new StringBuilder();
        if (getStreet() != null && !getStreet().trim().isEmpty()) {
            sb.append(getStreet());
        }
        if (getCity() != null && !getCity().trim().isEmpty()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(getCity());
        }
        if (getState() != null && !getState().trim().isEmpty()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(getState());
        }
        if (getZipCode() != null && !getZipCode().trim().isEmpty()) {
            if (sb.length() > 0) sb.append(" ");
            sb.append(getZipCode());
        }
        if (getCountry() != null && !getCountry().trim().isEmpty()) {
            if (sb.length() > 0) sb.append(", ");
            sb.append(getCountry());
        }
        return sb.toString();
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Address address = (Address) o;
        return Objects.equals(getStreet(), address.getStreet()) &&
               Objects.equals(getCity(), address.getCity()) &&
               Objects.equals(getState(), address.getState()) &&
               Objects.equals(getZipCode(), address.getZipCode()) &&
               Objects.equals(getCountry(), address.getCountry());
    }

    @Override
    public int hashCode() {
        return Objects.hash(getStreet(), getCity(), getState(), getZipCode(), getCountry());
    }

    @Override
    public String toString() {
        return getFullAddress();
    }
}
