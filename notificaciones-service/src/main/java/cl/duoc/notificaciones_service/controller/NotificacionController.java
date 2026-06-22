package cl.duoc.notificaciones_service.controller;

import cl.duoc.notificaciones_service.dto.NotificacionDTO;
import cl.duoc.notificaciones_service.exception.ErrorResponse;
import cl.duoc.notificaciones_service.model.Notificacion;
import cl.duoc.notificaciones_service.service.NotificacionService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notificaciones")
public class NotificacionController {

    @Autowired
    private NotificacionService service;

    @Operation(
            summary = "Listar todas las notificaciones",
            description = "Metodo que muestra todas las notificaciones registradas"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Listado de notificaciones obtenido exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = NotificacionDTO.class)
            )
    )
    @GetMapping
    public ResponseEntity<?> listar() {
        return ResponseEntity.ok(service.findDTOList());
    }

    @Operation(
            summary = "Busca notificacion por id unico",
            description = "Metodo que busca una notificacion por su ID"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Notificacion encontrada",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = NotificacionDTO.class)
            )
    )
    @ApiResponse(
            responseCode = "404",
            description = "Notificacion no encontrada",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = ErrorResponse.class)
            )
    )
    @GetMapping("/{id}")
    public ResponseEntity<?> buscarPorId(@PathVariable Long id) {

        NotificacionDTO dto = service.findDTO(id);

        if (dto == null)
            return ResponseEntity.notFound().build();

        return ResponseEntity.ok(dto);
    }

    @Operation(
            summary = "Envia notificacion",
            description = "Metodo que envia una notificacion"
    )
    @ApiResponse(
            responseCode = "201",
            description = "Notificacion enviada exitosamente",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = Notificacion.class)
            )
    )
    @PostMapping
    public ResponseEntity<?> enviar(@RequestBody Notificacion notificacion) {

        return new ResponseEntity<>(
                service.save(notificacion),
                HttpStatus.CREATED
        );
    }

    @Operation(
            summary = "Elimina notificacion",
            description = "Metodo que elimina una notificacion"
    )
    @ApiResponse(
            responseCode = "204",
            description = "Notificacion eliminada exitosamente"
    )
    @DeleteMapping("/{id}")
    public ResponseEntity<?> eliminar(
            @PathVariable Long id
    ) {

        service.delete(id);

        return ResponseEntity.noContent().build();
    }

    @Operation(
            summary = "Busca notificaciones por cliente",
            description = "Metodo que busca notificaciones por id de cliente"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Notificaciones encontradas",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = NotificacionDTO.class)
            )
    )
    @GetMapping("/reportes/cliente/{idCliente}")
    public ResponseEntity<?> porCliente(@PathVariable Long idCliente) {
        return ResponseEntity.ok(
                service.findDTOList().stream()
                        .filter(n -> n.getIdCliente().equals(idCliente))
                        .toList()
        );
    }

    @Operation(
            summary = "Busca notificaciones por tipo",
            description = "Metodo que busca notificaciones por su tipo"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Notificaciones encontradas",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = NotificacionDTO.class)
            )
    )
    @GetMapping("/reportes/tipo")
    public ResponseEntity<?> porTipo(
            @RequestParam String tipo
    ) {

        return ResponseEntity.ok(
                service.porTipo(tipo)
        );
    }

    @Operation(
            summary = "Busca notificaciones por estado",
            description = "Metodo que busca notificaciones por su estado"
    )
    @ApiResponse(
            responseCode = "200",
            description = "Notificaciones encontradas",
            content = @Content(
                    mediaType = "application/json",
                    schema = @Schema(implementation = NotificacionDTO.class)
            )
    )
    @GetMapping("/reportes/estado")
    public ResponseEntity<?> porEstado(
            @RequestParam String estado
    ) {

        return ResponseEntity.ok(
                service.porEstado(estado)
        );
    }
}