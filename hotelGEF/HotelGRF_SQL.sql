CREATE DATABASE hotelGEF 
charset utf8mb4
COLLATE utf8mb4_spanish2_ci;
USE hotelGEF;

CREATE TABLE clienteGEF (
  idCliente INT AUTO_INCREMENT PRIMARY KEY,
  nombre VARCHAR(100) NOT NULL,
  apellidos VARCHAR(150) NOT NULL,
  email VARCHAR(150),
  dni VARCHAR(20),
  clave VARCHAR(100)
);
TRUNCATE TABLE clienteGEF;
