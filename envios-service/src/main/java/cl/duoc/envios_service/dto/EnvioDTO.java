package cl.duoc.envios_service.dto;
import lombok.Data;

import java.time.LocalDateTime;

@Data
public class EnvioDTO {
    private Long idEnvio;
    private Long idPedido;
    private String direccionEntrega;
    private LocalDateTime fechaEnvio;
    private String estadoEnvio;
}
