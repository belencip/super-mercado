package cl.duoc.productos_service.dto;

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

    private Long idProveedor;
    private String nombreProveedor;
}