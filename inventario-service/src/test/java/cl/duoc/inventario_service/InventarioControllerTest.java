package cl.duoc.inventario_service;

import cl.duoc.inventario_service.controller.InventarioController;
import cl.duoc.inventario_service.model.Inventario;
import cl.duoc.inventario_service.service.InventarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.http.MediaType;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(InventarioController.class)
@DisplayName("Pruebas unitarias para InventarioController")
public class InventarioControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private InventarioService inventarioService;

    private Inventario inventarioMock;

    @BeforeEach
    public void setUp() {
        inventarioMock = new Inventario();
        inventarioMock.setIdInventario(1L);
        inventarioMock.setProductoId(100L);
        inventarioMock.setCantidadDisponible(20);
    }

    @Test
    @DisplayName("GET /api/v1/inventario - Listar todo retorna 200")
    public void testListar() throws Exception {
        //1- arrange
        List<Inventario> lista = Arrays.asList(inventarioMock);
        when(inventarioService.findAll()).thenReturn(lista);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/inventario"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/v1/inventario/{id} - Buscar existente retorna 200")
    public void testBuscarPorIdExistente() throws Exception {
        //1- arrange
        when(inventarioService.findById(1L)).thenReturn(inventarioMock);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/inventario/1"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/v1/inventario/{id} - Buscar inexistente retorna 404")
    public void testBuscarPorIdNoExistente() throws Exception {
        //1- arrange
        when(inventarioService.findById(99L)).thenReturn(null);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/inventario/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("POST /api/v1/inventario - Crear retorna 201")
    public void testRegistrar() throws Exception {
        //1- arrange
        when(inventarioService.save(any(Inventario.class))).thenReturn(inventarioMock);

        //2- Act & Assert
        mockMvc.perform(post("/api/v1/inventario")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productoId\":100,\"cantidadDisponible\":20}"))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("PUT /api/v1/inventario/{id} - Actualizar existente retorna 200")
    public void testActualizarExistente() throws Exception {
        //1- arrange
        when(inventarioService.update(eq(1L), any(Inventario.class))).thenReturn(inventarioMock);

        //2- Act & Assert
        mockMvc.perform(put("/api/v1/inventario/1")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productoId\":100,\"cantidadDisponible\":50}"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("PUT /api/v1/inventario/{id} - Actualizar inexistente retorna 404")
    public void testActualizarNoExistente() throws Exception {
        //1- arrange
        when(inventarioService.update(eq(99L), any(Inventario.class))).thenReturn(null);

        //2- Act & Assert
        mockMvc.perform(put("/api/v1/inventario/99")
                        .contentType(MediaType.APPLICATION_JSON)
                        .content("{\"productoId\":100,\"cantidadDisponible\":50}"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("DELETE /api/v1/inventario/{id} - Eliminar retorna 204")
    public void testEliminar() throws Exception {
        //1- arrange
        //2- Act & Assert
        mockMvc.perform(delete("/api/v1/inventario/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("GET /api/v1/inventario/listado - Listar DTO retorna 200")
    public void testListarDTO() throws Exception {
        //1- arrange
        when(inventarioService.findDTOList()).thenReturn(Arrays.asList());

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/inventario/listado"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/v1/inventario/producto/{id} - Buscar por producto existente retorna 200")
    public void testBuscarPorProductoExistente() throws Exception {
        //1- arrange
        when(inventarioService.buscarPorProducto(100L)).thenReturn(inventarioMock);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/inventario/producto/100"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/v1/inventario/producto/{id} - Buscar por producto inexistente retorna 404")
    public void testBuscarPorProductoNoExistente() throws Exception {
        //1- arrange
        when(inventarioService.buscarPorProducto(99L)).thenReturn(null);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/inventario/producto/99"))
                .andExpect(status().isNotFound());
    }

    @Test
    @DisplayName("GET /api/v1/inventario/reportes/bajo-stock - Filtrar bajo stock retorna 200")
    public void testBajoStock() throws Exception {
        //1- arrange
        List<Inventario> lista = Arrays.asList(inventarioMock);
        when(inventarioService.bajoStock(30)).thenReturn(lista);

        //2- Act & Assert
        mockMvc.perform(get("/api/v1/inventario/reportes/bajo-stock")
                        .param("umbral", "30"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("POST /api/v1/inventario/reservar - Reservar stock retorna 200")
    public void testReservarStock() throws Exception {
        //1- arrange
        doNothing().when(inventarioService).reservarStock(100L, 5);

        //2- Act & Assert
        mockMvc.perform(post("/api/v1/inventario/reservar")
                        .param("productoId", "100")
                        .param("cantidad", "5"))
                .andExpect(status().isOk());
    }
}