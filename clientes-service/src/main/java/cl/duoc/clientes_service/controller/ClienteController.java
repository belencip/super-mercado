package cl.duoc.clientes_service.controller;

import cl.duoc.clientes_service.dto.ClienteDTO;
import cl.duoc.clientes_service.exception.ErrorResponse;
import cl.duoc.clientes_service.model.Cliente;
import cl.duoc.clientes_service.service.ClienteService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @Operation(
            summary = "Listar todos los clientes",
            description = "Metodo que muestra todos los clientes registrados"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Listado de clientes obtenido exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Cliente.class)
            )
    )
    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(clienteService.findAll());
    }

    @Operation(
            summary = "Busca cliente por id unico",
            description = "Metodo que busca un cliente por su ID"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Cliente encontrado",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Cliente.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Cliente no encontrado",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.findById(id));
    }

    @Operation(
            summary = "Registra cliente",
            description = "Metodo que registra un cliente"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Cliente registrado exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Cliente.class)
            )
    )
    @PostMapping
    public ResponseEntity<?> registrar(@Valid @RequestBody Cliente cliente) {
        return new ResponseEntity<>(clienteService.save(cliente), HttpStatus.CREATED);
    }

    @Operation(
            summary = "Actualiza un cliente",
            description = "Metodo que actualiza un cliente"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Cliente actualizado exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Cliente.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Cliente no encontrado",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @PutMapping("/{id}")
    public ResponseEntity<?> actualizar(@PathVariable Long id, @Valid @RequestBody Cliente cliente) {
        return ResponseEntity.ok(clienteService.update(id, cliente));
    }

    @Operation(
            summary = "Elimina cliente",
            description = "Metodo que elimina un cliente"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Cliente eliminado exitosamente"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<?> borrar(@PathVariable Long id) {
        clienteService.delete(id);
        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Listar clientes DTO",
            description = "Metodo que muestra todos los clientes en formato DTO"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Listado de clientes DTO obtenido exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ClienteDTO.class)
            )
    )
    @GetMapping("/listado")
    public ResponseEntity<?> listarDTO() {
        return ResponseEntity.ok(clienteService.findDTOList());
    }

    @Operation(
            summary = "Busca cliente DTO por id unico",
            description = "Metodo que busca un cliente en formato DTO por su ID"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Cliente DTO encontrado",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ClienteDTO.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Cliente no encontrado",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GetMapping("/listado/{id}")
    public ResponseEntity<?> buscarDTO(@PathVariable Long id) {
        return ResponseEntity.ok(clienteService.findDTO(id));
    }

    @Operation(
            summary = "Busca clientes por nombre",
            description = "Metodo que busca clientes por su nombre"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Clientes encontrados",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Cliente.class)
            )
    )
    @GetMapping("/reportes/nombre")
    public ResponseEntity<?> clientesPorNombre(@RequestParam String nombre) {
        return ResponseEntity.ok(clienteService.clientesPorNombre(nombre));
    }

    @Operation(
            summary = "Busca clientes por apellido",
            description = "Metodo que busca clientes por su apellido"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Clientes encontrados",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Cliente.class)
            )
    )
    @GetMapping("/reportes/apellido")
    public ResponseEntity<?> clientesPorApellido(@RequestParam String apellido) {
        return ResponseEntity.ok(clienteService.clientesPorApellido(apellido));
    }

    @Operation(
            summary = "Busca cliente por email",
            description = "Metodo que busca un cliente por su email"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Cliente encontrado",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Cliente.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Cliente no encontrado",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GetMapping("/reportes/email/{email}")
    public ResponseEntity<?> clientePorEmail(@PathVariable String email) {
        return ResponseEntity.ok(clienteService.clientePorEmail(email));
    }

    @Operation(
            summary = "Busca clientes por telefono",
            description = "Metodo que busca clientes por su telefono"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Clientes encontrados",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Cliente.class)
            )
    )
    @GetMapping("/reportes/telefono")
    public ResponseEntity<?> clientesPorTelefono(@RequestParam String telefono) {
        return ResponseEntity.ok(clienteService.clientesPorTelefono(telefono));
    }

    @Operation(
            summary = "Busca clientes sin direccion",
            description = "Metodo que muestra los clientes que no tienen direccion registrada"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Clientes sin direccion encontrados",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Cliente.class)
            )
    )
    @GetMapping("/reportes/sin-direccion")
    public ResponseEntity<?> clientesSinDireccion() {
        return ResponseEntity.ok(clienteService.clientesSinDireccion());
    }
}