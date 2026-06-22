package cl.duoc.notificaciones_service.service;
import cl.duoc.notificaciones_service.dto.NotificacionDTO;
import cl.duoc.notificaciones_service.mapper.NotificacionMapper;
import cl.duoc.notificaciones_service.model.Notificacion;
import cl.duoc.notificaciones_service.repository.NotificacionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class NotificacionService {
    @Autowired
    private NotificacionRepository repository;

    @Autowired
    private NotificacionMapper mapper;

    public List<Notificacion> findAll() {

        return repository.findAll();
    }

    public Notificacion findById(Long id) {

        return repository.findById(id).orElse(null);
    }

    public Notificacion save(Notificacion notificacion) {
        notificacion.setFechaEnvio(LocalDateTime.now());
        notificacion.setEstado("ENVIADO");
        return repository.save(notificacion);
    }

    public void delete(Long id) {

        repository.deleteById(id);
    }

    public List<Notificacion> porCliente(
            Long idCliente
    ) {

        return repository.findByIdCliente(
                idCliente
        );
    }

    public List<Notificacion> porTipo(
            String tipo
    ) {

        return repository.findByTipo(tipo);
    }

    public List<Notificacion> porEstado(
            String estado
    ) {

        return repository.findByEstado(estado);
    }

    public NotificacionDTO findDTO(
            Long id
    ) {

        return mapper.toDTO(
                findById(id)
        );
    }

    public List<NotificacionDTO> findDTOList() {

        return mapper.toDTOList(
                findAll()
        );
    }
}
