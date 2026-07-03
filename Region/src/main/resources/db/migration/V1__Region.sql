CREATE TABLE regiones(
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         nombre VARCHAR(100) NOT NULL UNIQUE,
                         clima_predominante VARCHAR(50),
                         generacion INT,
                         numero_ciudades INT,
                         numero_gimnasios INT
);