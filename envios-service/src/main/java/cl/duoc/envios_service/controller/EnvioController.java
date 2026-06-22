package cl.duoc.envios_service.controller;

import cl.duoc.envios_service.model.Envio;
import cl.duoc.envios_service.service.EnvioService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/envios")
public class EnvioController {

    @Autowired
    private EnvioService service;

    @Operation(
            summary = "Lista envíos",
            description = "Método que lista todos los envíos"
    )
    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.findAll());
    }

    @Operation(
            summary = "Busca envío por id",
            description = "Método que busca un envío por su ID"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Envío encontrado"
    )
    @ApiResponse(
            responseCode = "404",
            description = "Envío no encontrado"
    )
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {

        Envio envio = service.findById(id);

        if (envio == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(envio);
    }

    @Operation(
            summary = "Crea envío desde pedido",
            description = "Método que crea un envío asociado a un pedido"
    )
    @PostMapping("/{idPedido}")
    public ResponseEntity<?> crear(@PathVariable Long idPedido) {

        Envio nuevo = service.crearEnvio(idPedido);

        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @Operation(
            summary = "Actualiza estado de envío",
            description = "Método que actualiza el estado de un envío"
    )
    @PutMapping("/{id}/estado")
    public ResponseEntity<?> actualizarEstado(
            @PathVariable Long id,
            @RequestParam String estado
    ) {

        Envio actualizado = service.actualizarEstado(id, estado);

        if (actualizado == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(actualizado);
    }

    @Operation(
            summary = "Elimina envío",
            description = "Método que elimina un envío"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Filtra envíos por estado",
            description = "Método que filtra envíos por estado"
    )
    @GetMapping("/estado")
    public ResponseEntity<?> porEstado(@RequestParam String estado) {
        return ResponseEntity.ok(service.porEstado(estado));
    }

    @Operation(
            summary = "Filtra envíos por pedido",
            description = "Método que filtra envíos por pedido"
    )
    @GetMapping("/pedido/{idPedido}")
    public ResponseEntity<?> porPedido(@PathVariable Long idPedido) {
        return ResponseEntity.ok(service.porPedido(idPedido));
    }

    @Operation(
            summary = "Filtra envíos por cliente",
            description = "Método que filtra envíos por cliente"
    )
    @GetMapping("/cliente/{idCliente}")
    public ResponseEntity<?> porCliente(@PathVariable Long idCliente) {
        return ResponseEntity.ok(service.porCliente(idCliente));
    }
}