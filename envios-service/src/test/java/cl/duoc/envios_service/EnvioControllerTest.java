package cl.duoc.envios_service;

import cl.duoc.envios_service.controller.EnvioController;
import cl.duoc.envios_service.model.Envio;
import cl.duoc.envios_service.service.EnvioService;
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

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(EnvioController.class)
@DisplayName("Pruebas unitarias para EnvioController")
public class EnvioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private EnvioService envioService;

    private Envio envioMock;

    @BeforeEach
    public void setUp() {
        envioMock = new Envio();
        envioMock.setIdEnvio(1L);
        envioMock.setIdPedido(10L);
        envioMock.setIdCliente(5L);
        envioMock.setNombreCliente("Juan Perez");
        envioMock.setDireccionEntrega("Calle Falsa 123");
        envioMock.setFechaEnvio(LocalDateTime.now());
        envioMock.setEstadoEnvio("PENDIENTE");
    }

    @Test
    @DisplayName("GET /api/v1/envios - Listar todos retorna 200")
    public void testListar() throws Exception {
        //1- arrange
        List<Envio> lista = Arrays.asList(envioMock);
        when(envioService.findAll()).thenReturn(lista);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/envios"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/v1/envios/{id} - Buscar envio existente retorna 200")
    public void testBuscarPorIdExistente() throws Exception {
        //1- arrange
        when(envioService.findById(1L)).thenReturn(envioMock);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/envios/1"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/v1/envios/{id} - Buscar envio inexistente retorna 404")
    public void testBuscarPorIdNoExistente() throws Exception {
        //1- arrange
        when(envioService.findById(99L)).thenReturn(null);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/envios/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/v1/envios/{idPedido} - Crear envio retorna 201")
    public void testCrear() throws Exception {
        //1- arrange
        when(envioService.crearEnvio(10L)).thenReturn(envioMock);

        //2- Act & Assert
        mockMvc.perform(post("/api/v1/envios/10"))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("PUT /api/v1/envios/{id}/estado - Actualizar estado existente retorna 200")
    public void testActualizarEstadoExistente() throws Exception {
        //1- arrange
        when(envioService.actualizarEstado(1L, "ENTREGADO")).thenReturn(envioMock);

        //2- Act & Assert
        mockMvc.perform(put("/api/v1/envios/1/estado")
                        .param("estado", "ENTREGADO"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("PUT /api/v1/envios/{id}/estado - Actualizar estado inexistente retorna 404")
    public void testActualizarEstadoNoExistente() throws Exception {
        //1- arrange
        when(envioService.actualizarEstado(99L, "ENTREGADO")).thenReturn(null);

        //2- Act & Assert
        mockMvc.perform(put("/api/v1/envios/99/estado")
                        .param("estado", "ENTREGADO"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/v1/envios/{id} - Eliminar envio retorna 204")
    public void testEliminar() throws Exception {
        //1- arrange
        //2- Act & Assert
        mockMvc.perform(delete("/api/v1/envios/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("GET /api/v1/envios/estado - Filtrar por estado retorna 200")
    public void testPorEstado() throws Exception {
        //1- arrange
        List<Envio> lista = Arrays.asList(envioMock);
        when(envioService.porEstado("PENDIENTE")).thenReturn(lista);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/envios/estado")
                        .param("estado", "PENDIENTE"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/v1/envios/pedido/{idPedido} - Filtrar por pedido retorna 200")
    public void testPorPedido() throws Exception {
        //1- arrange
        List<Envio> lista = Arrays.asList(envioMock);
        when(envioService.porPedido(10L)).thenReturn(lista);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/envios/pedido/10"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/v1/envios/cliente/{idCliente} - Filtrar por cliente retorna 200")
    public void testPorCliente() throws Exception {
        //1- arrange
        List<Envio> lista = Arrays.asList(envioMock);
        when(envioService.porCliente(5L)).thenReturn(lista);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/envios/cliente/5"))
                .andExpect(status().isOk());
    }
}