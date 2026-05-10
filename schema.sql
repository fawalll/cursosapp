-- ============================================================
-- schema.sql - Plataforma de Cursos Online
-- Autor: Mohamed Abdelfattah Elfawal
-- Módulo: Programación UT8 - IES Pío Baroja
-- ============================================================

CREATE DATABASE IF NOT EXISTS cursosdb
    CHARACTER SET utf8mb4
    COLLATE utf8mb4_unicode_ci;

USE cursosdb;

-- Usuario con permisos de escritura
CREATE USER IF NOT EXISTS 'cursosuser'@'localhost' IDENTIFIED BY 'cursos1234';
GRANT ALL PRIVILEGES ON cursosdb.* TO 'cursosuser'@'localhost';
FLUSH PRIVILEGES;

-- Tabla Profesores
DROP TABLE IF EXISTS curso;
DROP TABLE IF EXISTS profesor;

CREATE TABLE profesor (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    apellidos VARCHAR(150) NOT NULL,
    especialidad VARCHAR(100) NOT NULL,
    valoracion_media DOUBLE NOT NULL
);

-- Tabla Cursos
CREATE TABLE curso (
    id BIGINT AUTO_INCREMENT PRIMARY KEY,
    titulo VARCHAR(200) NOT NULL,
    categoria VARCHAR(100) NOT NULL,
    precio DOUBLE NOT NULL,
    duracion_horas INT NOT NULL,
    profesor_id BIGINT,
    CONSTRAINT fk_profesor FOREIGN KEY (profesor_id) REFERENCES profesor(id)
);
