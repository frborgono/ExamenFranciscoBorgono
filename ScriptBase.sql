DROP DATABASE IF EXISTS vivero_examen;
CREATE DATABASE vivero_examen;
USE vivero_examen;

CREATE TABLE planta (
                        id INT NOT NULL AUTO_INCREMENT PRIMARY KEY,
                        tipo VARCHAR(20) NOT NULL,
                        nombre VARCHAR(40) NOT NULL,
                        stock int NOT NULL,
                        de_temporada BOOLEAN NOT NULL DEFAULT FALSE,
                        color VARCHAR(20),
                        necesita_transporte BOOLEAN NOT NULL DEFAULT FALSE,
                        ubicacion VARCHAR(30),
                        peso DOUBLE

)