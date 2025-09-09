-- Datos de prueba para el nuevo esquema

-- Insertar direcciones
INSERT INTO Direcciones (calle, ciudad, estado, codigoPostal, pais) VALUES 
('Calle Falsa 123', 'Ciudad de México', 'CDMX', '01000', 'México'),
('Avenida Reforma 456', 'Ciudad de México', 'CDMX', '06600', 'México'),
('Calle Principal 789', 'Guadalajara', 'Jalisco', '44100', 'México');

-- Insertar personas
INSERT INTO Personas (nombre, email) VALUES 
('John Doe', 'john.doe@email.com'),
('María García', 'maria.garcia@email.com'),
('Carlos López', 'carlos.lopez@email.com');

-- Vincular personas con direcciones
INSERT INTO PersonaDirecciones (personaId, direccionId) VALUES 
(1, 1), -- John Doe vive en Calle Falsa 123
(1, 2), -- John Doe también tiene dirección en Reforma
(2, 1), -- María García comparte la dirección de Calle Falsa 123
(3, 3); -- Carlos López vive en Guadalajara

-- Insertar teléfonos
INSERT INTO Telefonos (personaId, telefono) VALUES 
(1, '555-7654321'),
(1, '666-1234567'),
(2, '555-9876543'),
(3, '333-5555555');
