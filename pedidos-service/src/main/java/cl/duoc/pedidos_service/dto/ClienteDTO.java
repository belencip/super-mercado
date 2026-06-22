package cl.duoc.pedidos_service.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({"idCliente", "nombre", "email", "telefono", "direccion"})
public class ClienteDTO {
    private Long idCliente;
    private String nombre;
    private String email;
    private String telefono;
    private String direccion;
}