INSERT INTO notificaciones (
    id_cliente,
    tipo,
    mensaje,
    fecha_envio,
    estado
) VALUES
      (1, 'EMAIL', 'Bienvenido al sistema', NOW(), 'ENVIADO'),
      (2, 'SMS', 'Tu pedido fue confirmado', NOW(), 'ENVIADO'),
      (3, 'EMAIL', 'Tu pago fue recibido', NOW(), 'ENVIADO'),
      (1, 'PUSH', 'Tienes una nueva oferta', NOW(), 'ENVIADO');