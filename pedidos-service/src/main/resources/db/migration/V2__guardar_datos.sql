INSERT INTO pedidos
(id_cliente, id_producto, cantidad, total, estado, pagado, fecha_pedido)
VALUES
    (1, 1, 1, 1000, 'INCOMPLETO', false, NOW()),
    (2, 2, 2, 2000, 'COMPLETADO', true, NOW()),
    (3, 3, 1, 1500, 'COMPLETADO', true, NOW()),
    (1, 4, 1, 800, 'INCOMPLETO', false, NOW()),
    (4, 5, 3, 3000, 'COMPLETADO', true, NOW());