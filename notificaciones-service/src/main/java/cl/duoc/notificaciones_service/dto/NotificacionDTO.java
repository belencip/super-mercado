package cl.duoc.notificaciones_service.dto;

import lombok.Data;

import java.time.LocalDateTime;

@Data
public class NotificacionDTO {
    private Long idNotificacion;
    private Long idCliente;
    private String tipo;
    private String mensaje;
    private LocalDateTime fechaEnvio;
    private String estado;
}
