CREATE TABLE envios (
    id_envio BIGINT AUTO_INCREMENT PRIMARY KEY,
    id_pedido BIGINT NOT NULL,
    id_cliente BIGINT NOT NULL,
    nombre_cliente VARCHAR(100),
    direccion_entrega VARCHAR(255) NOT NULL,
    fecha_envio DATETIME,
    estado_envio VARCHAR(20)
);