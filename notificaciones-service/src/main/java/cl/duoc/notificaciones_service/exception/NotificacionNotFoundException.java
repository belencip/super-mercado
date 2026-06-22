package cl.duoc.notificaciones_service.exception;

public class NotificacionNotFoundException extends RuntimeException{
    public NotificacionNotFoundException(
            String mensaje
    ) {
        super(mensaje);
    }
}
