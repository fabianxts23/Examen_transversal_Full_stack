CREATE TABLE perfiles(
                         id BIGINT AUTO_INCREMENT PRIMARY KEY,
                         nombre VARCHAR(100) NOT NULL,
                         edad INT,
                         cant_pokemon INT,
                         nivel_entrenador INT,
                         biografia VARCHAR(300)
);