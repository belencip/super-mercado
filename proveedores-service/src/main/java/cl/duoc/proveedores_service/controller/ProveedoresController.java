package cl.duoc.proveedores_service.controller;

import cl.duoc.proveedores_service.dto.ProveedorDTO;
import cl.duoc.proveedores_service.model.Proveedor;
import cl.duoc.proveedores_service.service.ProveedoresService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/proveedores")
public class ProveedoresController {

    @Autowired
    private ProveedoresService proveedorService;

    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(proveedorService.findAll());
    }

    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(proveedorService.findById(id));
    }

    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Proveedor p) {
        return new ResponseEntity<>(proveedorService.save(p), HttpStatus.CREATED);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Proveedor p) {
        return ResponseEntity.ok(proveedorService.update(id, p));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> borrar(@PathVariable Long id) {
        proveedorService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/listado")
    public ResponseEntity<?> listarDTO() {
        return ResponseEntity.ok(proveedorService.findDTOList());
    }

    @GetMapping("/listado/{id}")
    public ResponseEntity<?> buscarDTO(@PathVariable Long id) {
        return ResponseEntity.ok(proveedorService.findDTO(id));
    }

    @GetMapping("/reportes/nombre")
    public ResponseEntity<?> proveedoresPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(proveedorService.proveedoresPorNombre(nombre));
    }

    @GetMapping("/reportes/contacto")
    public ResponseEntity<?> proveedoresPorContacto(@RequestParam String contacto) {
        return ResponseEntity.ok(proveedorService.proveedoresPorContacto(contacto));
    }

    @GetMapping("/reportes/telefono")
    public ResponseEntity<?> proveedoresPorTelefono(@RequestParam String telefono) {
        return ResponseEntity.ok(proveedorService.proveedoresPorTelefono(telefono));
    }

    @GetMapping("/reportes/inicial")
    public ResponseEntity<?> proveedoresPorInicial(@RequestParam String letra) {
        return ResponseEntity.ok(proveedorService.proveedoresPorInicial(letra));
    }

    @GetMapping("/reportes/combinado")
    public ResponseEntity<?> proveedoresCombinado(@RequestParam String nombre, @RequestParam String direccion) {
        return ResponseEntity.ok(proveedorService.proveedoresCombinado(nombre, direccion));
    }
}