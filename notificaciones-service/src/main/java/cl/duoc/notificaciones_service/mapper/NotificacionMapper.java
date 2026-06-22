package cl.duoc.notificaciones_service.mapper;

import cl.duoc.notificaciones_service.dto.NotificacionDTO;
import cl.duoc.notificaciones_service.model.Notificacion;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class NotificacionMapper {

    public NotificacionDTO toDTO(
            Notificacion notificacion
    ) {

        if (notificacion == null)
            return null;

        NotificacionDTO dto =
                new NotificacionDTO();

        dto.setIdNotificacion(
                notificacion.getIdNotificacion()
        );

        dto.setIdCliente(
                notificacion.getIdCliente()
        );

        dto.setTipo(
                notificacion.getTipo()
        );

        dto.setMensaje(
                notificacion.getMensaje()
        );

        dto.setFechaEnvio(
                notificacion.getFechaEnvio()
        );

        dto.setEstado(
                notificacion.getEstado()
        );

        return dto;
    }

    public List<NotificacionDTO> toDTOList(
            List<Notificacion> listado
    ) {

        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}