package cl.duoc.notificaciones_service.repository;

import cl.duoc.notificaciones_service.model.Notificacion;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface NotificacionRepository
        extends JpaRepository<Notificacion, Long> {

    List<Notificacion> findByIdCliente(Long idCliente);

    List<Notificacion> findByTipo(String tipo);

    List<Notificacion> findByEstado(String estado);

    List<Notificacion> findByFechaEnvioBetween(
            LocalDateTime inicio,
            LocalDateTime fin
    );
}
