package cl.duoc.pedidos_service.controller;

import cl.duoc.pedidos_service.model.Pedido;
import cl.duoc.pedidos_service.service.PedidoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/api/pedidos")
public class PedidoController {

    @Autowired
    private final PedidoService service;

    public PedidoController(PedidoService service) {
        this.service = service;
    }

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.findAll());
    }

    @GetMapping("/dto")
    public ResponseEntity<?> listarDTO() {
        return ResponseEntity.ok(service.findDTOList());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        Pedido pedido = service.findById(id);
        if (pedido == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(pedido);
    }

    @PostMapping
    public ResponseEntity<?> crearPedido(@Valid @RequestBody Pedido pedido) {
        Pedido nuevo = service.crearPedido(pedido);
        return new ResponseEntity<>(nuevo, HttpStatus.CREATED);
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<?> actualizarEstado(
            @PathVariable Long id,
            @RequestParam String estado) {

        Pedido actualizado = service.actualizarEstado(id, estado);
        if (actualizado == null)
            return ResponseEntity.notFound().build();
        return ResponseEntity.ok(actualizado);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/reportes/estado")
    public ResponseEntity<?> porEstado(@RequestParam String estado) {
        return ResponseEntity.ok(service.porEstado(estado));
    }

    @GetMapping("/reportes/cliente/{clienteId}")
    public ResponseEntity<?> porCliente(@PathVariable Long clienteId) {
        return ResponseEntity.ok(service.porCliente(clienteId));
    }

    @GetMapping("/reportes/fechas")
    public ResponseEntity<?> porFechas(
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fin) {

        return ResponseEntity.ok(service.porFechas(inicio, fin));
    }
}