package cl.duoc.pedidos_service.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class PedidoDTO {
    private Long idPedido;
    private Long clienteId;
    private Long productoId;
    private String nombreCliente;
    private String direccionEntrega;
    private Integer cantidad;
    private Integer total;
    private String estado;
    private Boolean pagado;
    private LocalDateTime fechaPedido;
}