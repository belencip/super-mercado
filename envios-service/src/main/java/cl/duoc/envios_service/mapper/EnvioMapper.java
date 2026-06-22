package cl.duoc.envios_service.mapper;
import cl.duoc.envios_service.dto.EnvioDTO;
import cl.duoc.envios_service.model.Envio;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class EnvioMapper {
    public EnvioDTO toDTO(Envio envio) {

        if (envio == null)
            return null;

        EnvioDTO dto = new EnvioDTO();

        dto.setIdEnvio(envio.getIdEnvio());

        dto.setIdPedido(envio.getIdPedido());

        dto.setDireccionEntrega(
                envio.getDireccionEntrega()
        );

        dto.setFechaEnvio(
                envio.getFechaEnvio()
        );

        dto.setEstadoEnvio(
                envio.getEstadoEnvio()
        );

        return dto;
    }

    public List<EnvioDTO> toDTOList(
            List<Envio> listado
    ) {

        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}
