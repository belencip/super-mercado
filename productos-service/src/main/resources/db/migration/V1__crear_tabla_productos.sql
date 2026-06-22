CREATE TABLE productos (
    id_producto BIGINT AUTO_INCREMENT PRIMARY KEY,
    nombre VARCHAR(150) NOT NULL,
    descripcion VARCHAR(500),
    precio INT NOT NULL,
    categoria VARCHAR(50),
    id_proveedor BIGINT NOT NULL,
    nombre_proveedor VARCHAR(150) NOT NULL
);