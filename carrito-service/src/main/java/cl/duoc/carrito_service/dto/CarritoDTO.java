package cl.duoc.carrito_service.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@JsonPropertyOrder({
        "idCarrito",
        "idCliente",
        "nombreCliente",
        "idProducto",
        "cantidad",
        "subtotal",
        "fechaCreacion"
})
public class CarritoDTO {
    private Long idCarrito;
    private Long idCliente;
    private String nombreCliente;
    private Long idProducto;
    private Integer cantidad;
    private Integer subtotal;
    private LocalDateTime fechaCreacion;
}