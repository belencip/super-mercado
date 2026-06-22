package cl.duoc.proveedores_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "proveedores")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Proveedor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_proveedor")
    private Long idProveedor;

    @NotBlank(message = "El nombre de la empresa es obligatorio")
    @Size(max = 150, message = "El nombre no puede exceder 150 caracteres")
    @Column(nullable = false, length = 150)
    private String nombreEmpresa;

    @Size(max = 100, message = "El contacto no puede exceder 100 caracteres")
    @Column(length = 100)
    private String contacto;

    @Size(max = 20, message = "El telefono no puede exceder 20 caracteres")
    @Column(length = 20)
    private String telefono;

    @Size(max = 255, message = "La direccion no puede exceder 255 caracteres")
    @Column(length = 255)
    private String direccion;
}
