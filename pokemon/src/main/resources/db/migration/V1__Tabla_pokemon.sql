CREATE TABLE pokemon(
                          id BIGINT AUTO_INCREMENT PRIMARY KEY,
                          nombre VARCHAR(100) NOT NULL,
                          tipo VARCHAR(50) NOT NULL,
                          tipo_secundario VARCHAR(50),
                          nivel INT NOT NULL,
                          puntos_salud INT NOT NULL
);