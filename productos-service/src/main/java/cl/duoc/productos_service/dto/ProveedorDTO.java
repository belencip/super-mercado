package cl.duoc.productos_service.dto;

import lombok.Data;

@Data
public class ProveedorDTO {
    private Long idProveedor;
    private String nombreEmpresa;
    private String contacto;
    private String telefono;
    private String direccion;
}

