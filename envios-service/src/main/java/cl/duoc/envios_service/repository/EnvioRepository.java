package cl.duoc.envios_service.repository;
import cl.duoc.envios_service.model.Envio;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;
public interface EnvioRepository extends JpaRepository<Envio, Long>{
    List<Envio> findByEstadoEnvio(String estado);

    List<Envio> findByIdPedido(Long idPedido);

    List<Envio> findByIdCliente(Long idCliente);
}
