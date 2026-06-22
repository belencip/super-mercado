package cl.duoc.carrito_service.model;

import jakarta.persistence.*;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Entity
@Table(name = "carritos")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Carrito {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "id_carrito")
    private Long idCarrito;

    @NotNull(message = "El id_cliente es obligatorio")
    @Column(name = "id_cliente")
    private Long idCliente;

    @NotNull(message = "El id_producto es obligatorio")
    @Column(name = "id_producto")
    private Long idProducto;

    @Min(value = 1, message = "La cantidad debe ser mayor a 0")
    @Column(nullable = false)
    private Integer cantidad;

    @Min(value = 0, message = "El subtotal no puede ser negativo")
    @Column(nullable = false)
    private Integer subtotal;

    @Column(name = "fecha_creacion")
    private LocalDateTime fechaCreacion;


}