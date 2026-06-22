package cl.duoc.proveedores_service.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;

@Data
@JsonPropertyOrder({"idProveedor", "nombreEmpresa", "contacto", "telefono", "direccion"})
public class ProveedorDTO {
    private Long idProveedor;
    private String nombreEmpresa;
    private String contacto;
    private String telefono;
    private String direccion;
}