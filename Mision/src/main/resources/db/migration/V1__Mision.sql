CREATE TABLE mision(
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         nombre VARCHAR(150) NOT NULL,
                         categoria VARCHAR(50) NOT NULL,
                         dificultad INT NOT NULL,
                         recompensa VARCHAR(200) NOT NULL,
                         descripcion VARCHAR(500),
                         completada BOOLEAN DEFAULT FALSE
);