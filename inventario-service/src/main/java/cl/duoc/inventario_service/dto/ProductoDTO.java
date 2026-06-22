package cl.duoc.inventario_service.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({
        "idProducto",
        "nombre",
        "descripcion",
        "precio",
        "categoria"
})
public class ProductoDTO {
    private Long idProducto;
    private String nombre;
    private String descripcion;
    private Integer precio;
    private String categoria;
}