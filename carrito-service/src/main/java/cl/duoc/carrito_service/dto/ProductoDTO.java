package cl.duoc.carrito_service.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({
        "idProducto",
        "nombre",
        "categoria",
        "precio",
        "idProveedor",
        "nombreProveedor"
})
public class ProductoDTO {
    private Long idProducto;
    private String nombre;
    private String categoria;
    private Integer precio;

}