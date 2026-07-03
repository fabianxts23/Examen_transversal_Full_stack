CREATE TABLE batalla(
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         fecha_batalla DATE,
                         lugar VARCHAR(150) NOT NULL,
                         entrenador_retador_id VARCHAR(255) NOT NULL,
                         entrenador_retado_id VARCHAR(255) NOT NULL,
                         resultado VARCHAR(50) NOT NULL
);