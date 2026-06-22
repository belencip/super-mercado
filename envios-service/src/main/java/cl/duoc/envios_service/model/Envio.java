package cl.duoc.envios_service.model;
import jakarta.persistence.*;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "envios")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Envio {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_envio")
    private Long idEnvio;

    @NotNull(message = "El idPedido es obligatorio")
    @Column(name = "id_pedido")
    private Long idPedido;

    @NotNull(message = "El idCliente es obligatorio")
    @Column(name = "id_cliente")
    private Long idCliente;

    @NotBlank(message = "El nombreCliente es obligatorio")
    @Size(max = 100, message = "El nombreCliente no puede exceder 100 caracteres")
    @Column(nullable = false, length = 100)
    private String nombreCliente;

    @NotBlank(message =
            "La direccion es obligatoria")
    @Column(name = "direccion_entrega")
    private String direccionEntrega;

    @Column(name = "fecha_envio")
    private LocalDateTime fechaEnvio;

    @Column(name = "estado_envio")
    private String estadoEnvio;
}
