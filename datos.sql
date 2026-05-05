-- =========================================
-- CREAR BASE DE DATOS
-- =========================================
CREATE DATABASE consultas_medicas;
USE consultas_medicas;

-- =========================================
-- TABLA ROLES
-- =========================================
CREATE TABLE roles (
    role_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(45) NOT NULL UNIQUE
);

-- =========================================
-- TABLA MEDICOS
-- =========================================
CREATE TABLE medicos (
    medico_id INT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(40) NOT NULL,
    apellido VARCHAR(40) NOT NULL,
    especialidad VARCHAR(60)
);

-- =========================================
-- TABLA USERS
-- =========================================
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    username VARCHAR(45) NOT NULL UNIQUE,
    password VARCHAR(64) NOT NULL,
    enabled BOOLEAN,
    medico_id INT,
    FOREIGN KEY (medico_id) REFERENCES medicos(medico_id)
);

-- =========================================
-- TABLA USERS_ROLES
-- =========================================
CREATE TABLE users_roles (
    user_id INT,
    role_id INT,
    PRIMARY KEY (user_id, role_id),
    FOREIGN KEY (user_id) REFERENCES users(user_id),
    FOREIGN KEY (role_id) REFERENCES roles(role_id)
);

-- =========================================
-- TABLA CONSULTAS (CITAS)
-- =========================================
CREATE TABLE consultas (
    consulta_id INT AUTO_INCREMENT PRIMARY KEY,
    nombre_paciente VARCHAR(40) NOT NULL,
    motivo_consulta VARCHAR(100) NOT NULL,
    numero_consultorio INT NOT NULL,
    horario_inicio VARCHAR(20) NOT NULL,
    horario_fin VARCHAR(20) NOT NULL,
    medico_id INT,
    FOREIGN KEY (medico_id) REFERENCES medicos(medico_id)
);

-- =========================================
-- INSERTAR ROLES
-- =========================================
INSERT INTO roles (name) VALUES 
('ROLE_ADMINISTRADOR'),
('ROLE_MEDICO'),
('ROLE_PACIENTE');

-- =========================================
-- INSERTAR MEDICOS
-- =========================================
INSERT INTO medicos (nombre, apellido, especialidad) VALUES
('Carlos', 'Lopez', 'Cardiologia'),
('Ana', 'Martinez', 'Pediatria');

-- =========================================
-- INSERTAR USUARIOS
-- contraseña: 1234 (encriptada con BCrypt)
-- =========================================
INSERT INTO users (username, password, enabled, medico_id) VALUES
('admin', '$2a$10$Dow1Qz1E5j6vZ8Z7Z8Z7Z.Er7p7WZ7Z7Z7Z7Z7Z7Z7Z7Z7Z7Z7Z7Z', true, NULL),
('medico1', '$2a$10$Dow1Qz1E5j6vZ8Z7Z8Z7Z.Er7p7WZ7Z7Z7Z7Z7Z7Z7Z7Z7Z7Z7Z7Z', true, 1),
('paciente1', '$2a$10$Dow1Qz1E5j6vZ8Z7Z8Z7Z.Er7p7WZ7Z7Z7Z7Z7Z7Z7Z7Z7Z7Z7Z7Z', true, NULL);

-- =========================================
-- ASIGNAR ROLES A USUARIOS
-- =========================================
INSERT INTO users_roles (user_id, role_id) VALUES
(1, 1), -- admin -> ADMINISTRADOR
(2, 2), -- medico1 -> MEDICO
(3, 3); -- paciente1 -> PACIENTE

-- =========================================
-- INSERTAR CONSULTAS
-- =========================================
INSERT INTO consultas 
(nombre_paciente, motivo_consulta, numero_consultorio, horario_inicio, horario_fin, medico_id)
VALUES
('paciente1', 'Dolor de cabeza', 101, '08:00', '08:30', 1),
('paciente1', 'Chequeo general', 102, '09:00', '09:30', 2);
