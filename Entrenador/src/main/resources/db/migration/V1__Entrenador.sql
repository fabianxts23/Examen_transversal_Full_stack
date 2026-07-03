-- V1__Entrenador.sql
CREATE TABLE entrenadores (
                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              nombre VARCHAR(100) NOT NULL,
                              email VARCHAR(100) UNIQUE,
                              edad INT,
                              ciudad_origen VARCHAR(100),
                              nivel_entrenador INT
);

CREATE TABLE entrenadores_pokemon (
                                      id BIGINT AUTO_INCREMENT PRIMARY KEY,
                                      entrenador_id BIGINT NOT NULL,
                                      pokemon_id BIGINT NOT NULL
);