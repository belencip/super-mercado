package cl.duoc.notificaciones_service;

import cl.duoc.notificaciones_service.controller.NotificacionController;
import cl.duoc.notificaciones_service.dto.NotificacionDTO;
import cl.duoc.notificaciones_service.model.Notificacion;
import cl.duoc.notificaciones_service.service.NotificacionService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(NotificacionController.class)
@DisplayName("Pruebas unitarias para NotificacionController")
public class NotificacionesControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private NotificacionService notificacionService;

    private Notificacion notificacionMock;
    private NotificacionDTO notificacionDTOMock;

    @BeforeEach
    public void setUp() {
        notificacionMock = new Notificacion();
        notificacionMock.setIdNotificacion(1L);
        notificacionMock.setIdCliente(5L);
        notificacionMock.setTipo("EMAIL");
        notificacionMock.setMensaje("Su pedido fue enviado");
        notificacionMock.setFechaEnvio(LocalDateTime.now());
        notificacionMock.setEstado("ENVIADO");

        notificacionDTOMock = new NotificacionDTO();
        notificacionDTOMock.setIdNotificacion(1L);
        notificacionDTOMock.setIdCliente(5L);
        notificacionDTOMock.setTipo("EMAIL");
        notificacionDTOMock.setMensaje("Su pedido fue enviado");
        notificacionDTOMock.setFechaEnvio(LocalDateTime.now());
        notificacionDTOMock.setEstado("ENVIADO");
    }

    @Test
    @DisplayName("GET /api/notificaciones - Listar todos retorna 200")
    public void testListar() throws Exception {
        //1- arrange
        List<NotificacionDTO> listaDTO = Arrays.asList(notificacionDTOMock);
        when(notificacionService.findDTOList()).thenReturn(listaDTO);

        //2- Act & Assert
        mockMvc.perform(get("/api/notificaciones"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/notificaciones/{id} - Buscar notificacion existente retorna 200")
    public void testBuscarPorIdExistente() throws Exception {
        //1- arrange
        when(notificacionService.findDTO(1L)).thenReturn(notificacionDTOMock);

        //2- Act & Assert
        mockMvc.perform(get("/api/notificaciones/1"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/notificaciones/{id} - Buscar notificacion inexistente retorna 404")
    public void testBuscarPorIdNoExistente() throws Exception {
        //1- arrange
        when(notificacionService.findDTO(99L)).thenReturn(null);

        //2- Act & Assert
        mockMvc.perform(get("/api/notificaciones/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/notificaciones - Enviar notificacion retorna 201")
    public void testEnviar() throws Exception {
        //1- arrange
        when(notificacionService.save(any(Notificacion.class))).thenReturn(notificacionMock);

        //2- Act & Assert
        mockMvc.perform(post("/api/notificaciones")
                        .contentType("application/json")
                        .content("{\"idCliente\":5,\"tipo\":\"EMAIL\",\"mensaje\":\"Su pedido fue enviado\",\"estado\":\"ENVIADO\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("DELETE /api/notificaciones/{id} - Eliminar retorna 204")
    public void testEliminar() throws Exception {
        //1- arrange
        //2- Act & Assert
        mockMvc.perform(delete("/api/notificaciones/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("GET /api/notificaciones/reportes/cliente/{idCliente} - Filtrar por cliente retorna 200")
    public void testPorCliente() throws Exception {
        //1- arrange
        List<NotificacionDTO> listaDTO = Arrays.asList(notificacionDTOMock);
        when(notificacionService.findDTOList()).thenReturn(listaDTO);

        //2- Act & Assert
        mockMvc.perform(get("/api/notificaciones/reportes/cliente/5"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/notificaciones/reportes/tipo - Filtrar por tipo retorna 200")
    public void testPorTipo() throws Exception {
        //1- arrange
        List<Notificacion> lista = Arrays.asList(notificacionMock);
        when(notificacionService.porTipo("EMAIL")).thenReturn(lista);

        //2- Act & Assert
        mockMvc.perform(get("/api/notificaciones/reportes/tipo")
                        .param("tipo", "EMAIL"))
                .andExpect(status().isOk());
    }


    @Test
    @DisplayName("GET /api/notificaciones/reportes/estado - Filtrar por estado retorna 200")
    public void testPorEstado() throws Exception {
        //1- arrange
        List<Notificacion> lista = Arrays.asList(notificacionMock);
        when(notificacionService.porEstado("ENVIADO")).thenReturn(lista);

        //2- Act & Assert
        mockMvc.perform(get("/api/notificaciones/reportes/estado")
                        .param("estado", "ENVIADO"))
                .andExpect(status().isOk());
    }
}