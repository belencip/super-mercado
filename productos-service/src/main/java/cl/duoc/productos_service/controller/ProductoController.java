package cl.duoc.productos_service.controller;

import cl.duoc.productos_service.dto.ProductoDTO;
import cl.duoc.productos_service.model.Producto;
import cl.duoc.productos_service.service.ProductoService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(productoService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.findById(id));
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Producto p) {
        return new ResponseEntity<>(productoService.save(p), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Producto p) {
        return ResponseEntity.ok(productoService.update(id, p));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> borrar(@PathVariable Long id) {
        productoService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/listado")
    public ResponseEntity<?> listarDTO() {
        return ResponseEntity.ok(productoService.findDTOList());
    }

    @GetMapping("/listado/{id}")
    public ResponseEntity<?> buscarDTO(@PathVariable Long id) {
        return ResponseEntity.ok(productoService.findDTO(id));
    }

    @GetMapping("/reportes/nombre")
    public ResponseEntity<?> productosPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(productoService.productosPorNombre(nombre));
    }

    @GetMapping("/reportes/categoria")
    public ResponseEntity<?> productosPorCategoria(@RequestParam String categoria) {
        return ResponseEntity.ok(productoService.productosPorCategoria(categoria));
    }

    @GetMapping("/reportes/precio")
    public ResponseEntity<?> productosPorRangoPrecio(@RequestParam Integer min, @RequestParam Integer max) {
        return ResponseEntity.ok(productoService.productosPorRangoPrecio(min, max));
    }

    @GetMapping("/reportes/proveedor/{idProveedor}")
    public ResponseEntity<?> productosPorProveedor(@PathVariable Long idProveedor) {
        return ResponseEntity.ok(productoService.productosPorProveedor(idProveedor));
    }

    @GetMapping("/reportes/categoria-precio")
    public ResponseEntity<?> productosPorCategoriaYPrecio(@RequestParam String categoria, @RequestParam Integer min) {
        return ResponseEntity.ok(productoService.productosPorCategoriaYPrecio(categoria, min));
    }
}