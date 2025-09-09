package com.example.agenda.service;

import com.example.agenda.dao.PersonDao;
import com.example.agenda.dao.AddressDao;
import com.example.agenda.model.Person;
import com.example.agenda.model.Address;
import com.example.agenda.exception.ServiceException;

import java.sql.SQLException;
import java.util.List;
import java.util.Optional;

/**
 * Servicio para gestión de personas
 * Implementa conceptos de POO: Abstracción, Encapsulamiento
 * Patrón: Service Layer
 */
public class PersonService {
    private final PersonDao personDao;
    private final AddressDao addressDao;

    public PersonService() {
        this.personDao = new PersonDao();
        this.addressDao = new AddressDao();
    }

    /**
     * Crear una nueva persona
     */
    public Person createPerson(Person person) throws ServiceException {
        validatePerson(person);
        
        try {
            // Verificar si ya existe una persona con el mismo nombre y email
            if (person.getEmail() != null && !person.getEmail().trim().isEmpty()) {
                Optional<Person> existing = personDao.findByEmail(person.getEmail());
                if (existing.isPresent()) {
                    throw new ServiceException("Ya existe una persona con el email: " + person.getEmail());
                }
            }

            Person savedPerson = personDao.save(person);
            
            // Guardar direcciones asociadas
            for (Address address : person.getDirecciones()) {
                addressDao.save(address);
                personDao.linkPersonToAddress(savedPerson.getId(), address.getId());
            }
            
            return savedPerson;
        } catch (SQLException e) {
            throw new ServiceException("Error al crear persona: " + e.getMessage(), e);
        }
    }

    /**
     * Actualizar una persona existente
     */
    public Person updatePerson(Person person) throws ServiceException {
        validatePerson(person);
        
        if (person.getId() <= 0) {
            throw new ServiceException("ID de persona inválido para actualización");
        }

        try {
            // Verificar si el email ya existe en otra persona
            if (person.getEmail() != null && !person.getEmail().trim().isEmpty()) {
                Optional<Person> existing = personDao.findByEmail(person.getEmail());
                if (existing.isPresent() && existing.get().getId() != person.getId()) {
                    throw new ServiceException("Ya existe otra persona con el email: " + person.getEmail());
                }
            }

            Person updatedPerson = personDao.update(person);
            
            // Actualizar direcciones
            updatePersonAddresses(person);
            
            return updatedPerson;
        } catch (SQLException e) {
            throw new ServiceException("Error al actualizar persona: " + e.getMessage(), e);
        }
    }

    /**
     * Eliminar una persona
     */
    public void deletePerson(int personId) throws ServiceException {
        if (personId <= 0) {
            throw new ServiceException("ID de persona inválido");
        }

        try {
            personDao.delete(personId);
        } catch (SQLException e) {
            throw new ServiceException("Error al eliminar persona: " + e.getMessage(), e);
        }
    }

    /**
     * Obtener todas las personas
     */
    public List<Person> getAllPersons() throws ServiceException {
        try {
            return personDao.findAll();
        } catch (SQLException e) {
            throw new ServiceException("Error al obtener personas: " + e.getMessage(), e);
        }
    }

    /**
     * Buscar personas por nombre
     */
    public List<Person> searchPersonsByName(String name) throws ServiceException {
        if (name == null || name.trim().isEmpty()) {
            return getAllPersons();
        }

        try {
            return personDao.findByName(name.trim());
        } catch (SQLException e) {
            throw new ServiceException("Error al buscar personas: " + e.getMessage(), e);
        }
    }

    /**
     * Obtener persona por ID
     */
    public Optional<Person> getPersonById(int id) throws ServiceException {
        try {
            return personDao.findById(id);
        } catch (SQLException e) {
            throw new ServiceException("Error al obtener persona: " + e.getMessage(), e);
        }
    }

    /**
     * Agregar teléfono a una persona
     */
    public void addPhoneToPerson(int personId, String phone) throws ServiceException {
        if (personId <= 0) {
            throw new ServiceException("ID de persona inválido");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new ServiceException("Número de teléfono no puede estar vacío");
        }

        try {
            personDao.addTelefono(personId, phone.trim());
        } catch (SQLException e) {
            throw new ServiceException("Error al agregar teléfono: " + e.getMessage(), e);
        }
    }

    /**
     * Eliminar teléfono de una persona
     */
    public void removePhoneFromPerson(int personId, String phone) throws ServiceException {
        if (personId <= 0) {
            throw new ServiceException("ID de persona inválido");
        }
        if (phone == null || phone.trim().isEmpty()) {
            throw new ServiceException("Número de teléfono no puede estar vacío");
        }

        try {
            personDao.removeTelefono(personId, phone.trim());
        } catch (SQLException e) {
            throw new ServiceException("Error al eliminar teléfono: " + e.getMessage(), e);
        }
    }

    /**
     * Agregar dirección a una persona
     */
    public void addAddressToPerson(int personId, Address address) throws ServiceException {
        if (personId <= 0) {
            throw new ServiceException("ID de persona inválido");
        }
        validateAddress(address);

        try {
            // Buscar si ya existe una dirección igual
            Optional<Address> existingAddress = addressDao.findByDetails(
                address.getStreet(), address.getCity(), address.getState(), 
                address.getZipCode(), address.getCountry()
            );

            int addressId;
            if (existingAddress.isPresent()) {
                addressId = existingAddress.get().getId();
            } else {
                Address savedAddress = addressDao.save(address);
                addressId = savedAddress.getId();
            }

            personDao.linkPersonToAddress(personId, addressId);
        } catch (SQLException e) {
            throw new ServiceException("Error al agregar dirección: " + e.getMessage(), e);
        }
    }

    /**
     * Eliminar dirección de una persona
     */
    public void removeAddressFromPerson(int personId, int addressId) throws ServiceException {
        if (personId <= 0) {
            throw new ServiceException("ID de persona inválido");
        }
        if (addressId <= 0) {
            throw new ServiceException("ID de dirección inválido");
        }

        try {
            personDao.unlinkPersonFromAddress(personId, addressId);
        } catch (SQLException e) {
            throw new ServiceException("Error al eliminar dirección: " + e.getMessage(), e);
        }
    }

    // Métodos privados de validación

    private void validatePerson(Person person) throws ServiceException {
        if (person == null) {
            throw new ServiceException("Persona no puede ser nula");
        }
        if (person.getNombre() == null || person.getNombre().trim().isEmpty()) {
            throw new ServiceException("El nombre es obligatorio");
        }
        if (person.getNombre().trim().length() < 2) {
            throw new ServiceException("El nombre debe tener al menos 2 caracteres");
        }
        if (person.getEmail() != null && !person.getEmail().trim().isEmpty()) {
            if (!isValidEmail(person.getEmail())) {
                throw new ServiceException("Formato de email inválido");
            }
        }
    }

    private void validateAddress(Address address) throws ServiceException {
        if (address == null) {
            throw new ServiceException("Dirección no puede ser nula");
        }
        if (address.getStreet() == null || address.getStreet().trim().isEmpty()) {
            throw new ServiceException("La calle es obligatoria");
        }
        if (address.getCity() == null || address.getCity().trim().isEmpty()) {
            throw new ServiceException("La ciudad es obligatoria");
        }
    }

    private boolean isValidEmail(String email) {
        return email.matches("^[A-Za-z0-9+_.-]+@[A-Za-z0-9.-]+\\.[A-Za-z]{2,}$");
    }

    private void updatePersonAddresses(Person person) throws ServiceException {
        try {
            // Eliminar todas las relaciones existentes
            personDao.unlinkAllAddressesFromPerson(person.getId());
            
            // Agregar las nuevas direcciones
            for (Address address : person.getDirecciones()) {
                addAddressToPerson(person.getId(), address);
            }
        } catch (SQLException e) {
            throw new ServiceException("Error al actualizar direcciones: " + e.getMessage(), e);
        }
    }
}
