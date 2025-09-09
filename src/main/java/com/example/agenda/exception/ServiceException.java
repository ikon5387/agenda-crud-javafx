package com.example.agenda.exception;

/**
 * Excepción personalizada para errores de servicio
 * Implementa conceptos de POO: Herencia, Encapsulamiento
 */
public class ServiceException extends Exception {
    
    public ServiceException(String message) {
        super(message);
    }
    
    public ServiceException(String message, Throwable cause) {
        super(message, cause);
    }
}
