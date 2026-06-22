package cl.duoc.pedidos_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "pedidos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_pedido")
    private Long idPedido;

    @NotNull(message = "El clienteId es obligatorio")
    @Column(name = "id_cliente", nullable = false)
    private Long clienteId;

    @NotNull(message = "El productoId es obligatorio")
    @Column(name = "id_producto", nullable = false)
    private Long productoId;

    @Column(name = "nombre_cliente")
    private String nombreCliente;

    @Column(name = "direccion_entrega")
    private String direccionEntrega;

    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    @Column(nullable = false)
    private Integer cantidad;

    @Min(value = 0, message = "El total no puede ser negativo")
    @Column(nullable = false)
    private Integer total;

    @Column(length = 20)
    private String estado;

    private Boolean pagado;

    @Column(name = "fecha_pedido")
    private LocalDateTime fechaPedido;
}