CREATE TABLE pedidos (
                         id_pedido BIGINT AUTO_INCREMENT PRIMARY KEY,
                         id_cliente BIGINT NOT NULL,
                         id_producto BIGINT NOT NULL,
                         nombre_cliente VARCHAR(100),        -- ← NUEVO
                         direccion_entrega VARCHAR(255),     -- ← NUEVO
                         cantidad INT NOT NULL,
                         total INT,
                         estado VARCHAR(20),
                         pagado BOOLEAN,
                         fecha_pedido DATETIME
);