-- SCRIPT DE INICIALIZACIÓN: REFUGIO DE ANIMALES
-- Ejecutar este script en MySQL (Workbench)
-- Antes de ejecutar la aplicación Java

CREATE DATABASE IF NOT EXISTS refugio
  CHARACTER SET utf8mb4
  COLLATE utf8mb4_unicode_ci;

USE refugio;

CREATE TABLE IF NOT EXISTS clasificaciones (
                                               id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                               codigo VARCHAR(10) NOT NULL UNIQUE,
    nombre VARCHAR(50) NOT NULL
    );

CREATE TABLE IF NOT EXISTS personas (
                                        dni VARCHAR(9) PRIMARY KEY,
    nombre VARCHAR(100) NOT NULL,
    email VARCHAR(100) NOT NULL
    );

CREATE TABLE IF NOT EXISTS animales (
                                        id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                        nombre VARCHAR(100) NOT NULL,
    especie VARCHAR(50) NOT NULL,
    edad INT NOT NULL,
    estado VARCHAR(30) NOT NULL,
    descripcion_perdida TEXT,
    persona_id VARCHAR(9),
    FOREIGN KEY (persona_id) REFERENCES personas(dni) ON DELETE SET NULL
    );

CREATE TABLE IF NOT EXISTS animal_clasificacion (
                                                    animal_id BIGINT NOT NULL,
                                                    clasificacion_id BIGINT NOT NULL,
                                                    PRIMARY KEY (animal_id, clasificacion_id),
    FOREIGN KEY (animal_id) REFERENCES animales(id) ON DELETE CASCADE,
    FOREIGN KEY (clasificacion_id) REFERENCES clasificaciones(id) ON DELETE CASCADE
    );

INSERT INTO clasificaciones (codigo, nombre) VALUES
                                                 ('MAM', 'Mamífero'),
                                                 ('CAR', 'Carnívoro'),
                                                 ('HER', 'Herbívoro'),
                                                 ('AVE', 'Ave'),
                                                 ('REP', 'Reptil')
    ON DUPLICATE KEY UPDATE nombre = VALUES(nombre);

INSERT INTO personas (dni, nombre, email) VALUES
                                              ('12345678A', 'Sara Arroyo', 'sarita@gmail.com'),
                                              ('87654321B', 'Ale Velazquez', 'ale@gmail.com')
    ON DUPLICATE KEY UPDATE nombre = VALUES(nombre);

INSERT INTO animales (nombre, especie, edad, estado, descripcion_perdida, persona_id) VALUES
                                                                                          ('Rocky', 'perro', 3, 'RECIEN_ABANDONADO', 'Encontrado en la carretera con collar roto', NULL),
                                                                                          ('Luna', 'gato', 2, 'TIEMPO_EN_REFUGIO', 'Dejado en caja frente al refugio', '12345678A'),
                                                                                          ('Kiwi', 'ave', 1, 'PROXIMAMENTE_EN_ACOGIDA', 'Rescatado de un balcón', NULL)
    ON DUPLICATE KEY UPDATE nombre = VALUES(nombre);

INSERT INTO animal_clasificacion (animal_id, clasificacion_id) VALUES
                                                                   (1, 1), (1, 2),  -- Rocky
                                                                   (2, 1), (2, 2),  -- Luna
                                                                   (3, 4)           -- Kiwi
    ON DUPLICATE KEY UPDATE animal_id = VALUES(animal_id);