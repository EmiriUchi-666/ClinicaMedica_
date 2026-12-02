-- MySQL 8.0+ | Exportación de esquema reproducible. No contiene datos reales.
CREATE DATABASE IF NOT EXISTS clinica_medica CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
USE clinica_medica;
CREATE TABLE IF NOT EXISTS pacientes (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY, dni VARCHAR(8) NOT NULL UNIQUE,
 nombres VARCHAR(100) NOT NULL, apellidos VARCHAR(100) NOT NULL, fecha_nacimiento DATE NOT NULL,
 telefono VARCHAR(20) NOT NULL, correo VARCHAR(150) NOT NULL
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS medicos (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY, cmp VARCHAR(10) NOT NULL UNIQUE,
 nombres VARCHAR(100) NOT NULL, apellidos VARCHAR(100) NOT NULL, especialidad VARCHAR(100) NOT NULL,
 correo VARCHAR(150) NOT NULL, telefono VARCHAR(20) NOT NULL
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS formulas (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY, nombre VARCHAR(120) NOT NULL,
 composicion VARCHAR(1000) NOT NULL, forma_farmaceutica VARCHAR(100) NOT NULL,
 concentracion VARCHAR(100) NOT NULL, indicaciones VARCHAR(1000) NOT NULL
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS citas (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY, paciente_id BIGINT NOT NULL, medico_id BIGINT NOT NULL,
 fecha_hora DATETIME(6) NOT NULL, motivo VARCHAR(500) NOT NULL,
 estado ENUM('PROGRAMADA','ATENDIDA','CANCELADA') NOT NULL,
 CONSTRAINT fk_cita_paciente FOREIGN KEY (paciente_id) REFERENCES pacientes(id),
 CONSTRAINT fk_cita_medico FOREIGN KEY (medico_id) REFERENCES medicos(id),
 INDEX idx_cita_agenda (medico_id,fecha_hora,estado)
) ENGINE=InnoDB;
CREATE TABLE IF NOT EXISTS usuarios (
 id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY, username VARCHAR(60) NOT NULL UNIQUE,
 password VARCHAR(100) NOT NULL, rol VARCHAR(20) NOT NULL
) ENGINE=InnoDB;
-- DemoData crea las cuentas con BCrypt y registros ficticios al iniciar el backend.
