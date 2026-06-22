package cl.duoc.pedidos_service.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({"idProducto", "nombre", "precio"})
public class ProductoDTO {

    private Long idProducto;
    private String nombre;
    private Integer precio;
}