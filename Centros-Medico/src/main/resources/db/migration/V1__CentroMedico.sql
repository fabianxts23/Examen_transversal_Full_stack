CREATE TABLE centromedico(
                              id BIGINT AUTO_INCREMENT PRIMARY KEY,
                              nombre VARCHAR(150) NOT NULL,
    ciudad VARCHAR(100) NOT NULL,
    nombre_enfermera VARCHAR(100) NOT NULL,
    capacidad_camas INT,
    costo_curacion_basica INT
    );