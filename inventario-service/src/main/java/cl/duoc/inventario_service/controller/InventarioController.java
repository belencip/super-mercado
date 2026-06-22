package cl.duoc.inventario_service.controller;

import cl.duoc.inventario_service.model.Inventario;
import cl.duoc.inventario_service.service.InventarioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;

@RestController
@RequestMapping("api/inventario")
public class InventarioController {

    private final InventarioService service;

    public InventarioController(InventarioService service) {
        this.service = service;
    }

    @Operation(
            summary = "Lista inventario",
            description = "Método que lista todos los registros de inventario"
    )
    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(
            summary = "Busca inventario por ID",
            description = "Método que busca un registro de inventario por su ID"
    )
    @ApiResponse(responseCode = "200", description = "Inventario encontrado")
    @ApiResponse(responseCode = "404", description = "Inventario no encontrado")
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {

        Inventario inventario = service.findById(id);

        if (inventario == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(inventario);
    }

    @Operation(
            summary = "Crea registro de inventario",
            description = "Método que registra un nuevo producto en inventario"
    )
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Inventario inventario) {

        Inventario nuevo = service.save(inventario);

        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Actualiza inventario",
            description = "Método que actualiza un registro de inventario"
    )
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(
            @PathVariable Long id,
            @Valid @RequestBody Inventario inventario) {

        Inventario actualizado = service.update(id, inventario);

        if (actualizado == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(actualizado);
    }

    @Operation(
            summary = "Elimina inventario",
            description = "Método que elimina un registro de inventario"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Lista inventario DTO",
            description = "Método que retorna inventario en formato DTO"
    )
    @GetMapping("/listado")
    public ResponseEntity<?> listarDTO() {
        return ResponseEntity.ok(service.findDTOList());
    }

    @Operation(
            summary = "Busca inventario por producto",
            description = "Método que busca inventario por ID de producto"
    )
    @GetMapping("/producto/{id}")
    public ResponseEntity<?> buscarPorProducto(@PathVariable Long id) {

        Inventario inventario = service.buscarPorProducto(id);

        if (inventario == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(inventario);
    }

    @Operation(
            summary = "Reporte de bajo stock",
            description = "Método que filtra productos con stock bajo un umbral"
    )
    @GetMapping("/reportes/bajo-stock")
    public ResponseEntity<?> bajoStock(@RequestParam Integer umbral) {
        return ResponseEntity.ok(service.bajoStock(umbral));
    }

    @Operation(
            summary = "Reserva stock",
            description = "Método que reserva stock de un producto"
    )
    @PostMapping("/reservar")
    public ResponseEntity<?> reservarStock(
            @RequestParam Long productoId,
            @RequestParam Integer cantidad) {

        service.reservarStock(productoId, cantidad);

        return ResponseEntity.ok("Stock reservado correctamente");
    }
}