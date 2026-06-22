package cl.duoc.carrito_service.controller;
import cl.duoc.carrito_service.dto.CarritoDTO;
import cl.duoc.carrito_service.service.CarritoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/carrito")

public class CarritoController {
    @Autowired
    private CarritoService service;

    @GetMapping("/{clienteId}")
    public ResponseEntity<?> obtenerCarrito(
            @PathVariable Long clienteId
    ) {

        return ResponseEntity.ok(
                service.obtenerCarrito(clienteId)
        );
    }

    @PostMapping("/{clienteId}")
    public ResponseEntity<?> agregarProducto(
            @PathVariable Long clienteId,
            @Valid @RequestBody CarritoDTO dto
    ) {

        return ResponseEntity.ok(
                service.agregarProducto(clienteId, dto)
        );
    }

    @DeleteMapping("/{itemId}")
    public ResponseEntity<?> quitarProducto(@PathVariable Long itemId) {

        service.delete(itemId);

        return ResponseEntity.noContent().build();
    }

    @DeleteMapping("/{clienteId}/vaciar")
    public ResponseEntity<?> vaciarCarrito(
            @PathVariable Long clienteId
    ) {

        service.vaciarCarrito(clienteId);

        return ResponseEntity.noContent().build();
    }

    @GetMapping("/{clienteId}/subtotal")
    public ResponseEntity<?> subtotal(
            @PathVariable Long clienteId
    ) {

        return ResponseEntity.ok(
                service.calcularSubtotal(clienteId)
        );
    }
}
