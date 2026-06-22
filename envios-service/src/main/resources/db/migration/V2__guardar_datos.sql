INSERT INTO envios (id_pedido, id_cliente, nombre_cliente, direccion_entrega, fecha_envio, estado_envio)
VALUES
    (1, 1, 'Valentina', 'Av. Pajaritos 1234, Maipú', NOW(), 'PENDIENTE'),
    (2, 2, 'Carlos', 'Gran Avenida 456, San Miguel', NOW(), 'PENDIENTE'),
    (3, 3, 'María', 'Av. Providencia 789, Providencia', NOW(), 'PENDIENTE'),
    (4, 1, 'Valentina', 'Av. Pajaritos 1234, Maipú', NOW(), 'PENDIENTE'),
    (5, 4, 'Javier', 'Las Condes 1500, Santiago', NOW(), 'PENDIENTE');