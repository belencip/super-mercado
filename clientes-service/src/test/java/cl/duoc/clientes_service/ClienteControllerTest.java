package cl.duoc.clientes_service;

import cl.duoc.clientes_service.controller.ClienteController;
import cl.duoc.clientes_service.dto.ClienteDTO;
import cl.duoc.clientes_service.model.Cliente;
import cl.duoc.clientes_service.service.ClienteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.webmvc.test.autoconfigure.WebMvcTest;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.springframework.test.web.servlet.MockMvc;

import java.util.Arrays;
import java.util.List;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.*;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

@WebMvcTest(ClienteController.class)
@DisplayName("Pruebas unitarias para ClienteController")
public class ClienteControllerTest {

    @Autowired
    private MockMvc mockMvc;

    @MockitoBean
    private ClienteService clienteService;

    private Cliente clienteMock;
    private ClienteDTO clienteDTOMock;

    @BeforeEach
    public void setUp() {
        clienteMock = new Cliente();
        clienteMock.setIdCliente(1L);
        clienteMock.setNombre("Juan");
        clienteMock.setApellido("Perez");
        clienteMock.setEmail("juan@example.com");
        clienteMock.setTelefono("123456789");
        clienteMock.setDireccion("Calle Falsa 123");

        clienteDTOMock = new ClienteDTO();
        clienteDTOMock.setIdCliente(1L);
        clienteDTOMock.setNombre("Juan");
        clienteDTOMock.setApellido("Perez");
        clienteDTOMock.setEmail("juan@example.com");
        clienteDTOMock.setTelefono("123456789");
        clienteDTOMock.setDireccion("Calle Falsa 123");
    }

    @Test
    @DisplayName("GET /api/clientes - Listar todos retorna 200")
    public void testListar() throws Exception {
        //1- arrange
        List<Cliente> lista = Arrays.asList(clienteMock);
        when(clienteService.findAll()).thenReturn(lista);

        //2- Act & Assert
        mockMvc.perform(get("/api/clientes"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/clientes/{id} - Buscar por id retorna 200")
    public void testBuscarPorId() throws Exception {
        //1- arrange
        when(clienteService.findById(1L)).thenReturn(clienteMock);

        //2- Act & Assert
        mockMvc.perform(get("/api/clientes/1"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("POST /api/clientes - Registrar retorna 201")
    public void testRegistrar() throws Exception {
        //1- arrange
        when(clienteService.save(any(Cliente.class))).thenReturn(clienteMock);

        //2- Act & Assert
        mockMvc.perform(post("/api/clientes")
                        .contentType("application/json")
                        .content("{\"idCliente\":1,\"nombre\":\"Juan\",\"apellido\":\"Perez\",\"email\":\"juan@example.com\",\"telefono\":\"123456789\",\"direccion\":\"Calle Falsa 123\"}"))
                .andExpect(status().isCreated());
    }

    @Test
    @DisplayName("PUT /api/clientes/{id} - Actualizar retorna 200")
    public void testActualizar() throws Exception {
        //1- arrange
        when(clienteService.update(eq(1L), any(Cliente.class))).thenReturn(clienteMock);

        //2- Act & Assert
        mockMvc.perform(put("/api/clientes/1")
                        .contentType("application/json")
                        .content("{\"idCliente\":1,\"nombre\":\"Juan\",\"apellido\":\"Perez\",\"email\":\"juan@example.com\",\"telefono\":\"123456789\",\"direccion\":\"Calle Falsa 123\"}"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("DELETE /api/clientes/{id} - Eliminar retorna 204")
    public void testBorrar() throws Exception {
        //1- arrange
        //2- Act & Assert
        mockMvc.perform(delete("/api/clientes/1"))
                .andExpect(status().isNoContent());
    }

    @Test
    @DisplayName("GET /api/clientes/listado - Listar DTO retorna 200")
    public void testListarDTO() throws Exception {
        //1- arrange
        List<ClienteDTO> listaDTO = Arrays.asList(clienteDTOMock);
        when(clienteService.findDTOList()).thenReturn(listaDTO);

        //2- Act & Assert
        mockMvc.perform(get("/api/clientes/listado"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/clientes/listado/{id} - Buscar DTO retorna 200")
    public void testBuscarDTO() throws Exception {
        //1- arrange
        when(clienteService.findDTO(1L)).thenReturn(clienteDTOMock);

        //2- Act & Assert
        mockMvc.perform(get("/api/clientes/listado/1"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/clientes/reportes/nombre - Buscar por nombre retorna 200")
    public void testClientesPorNombre() throws Exception {
        //1- arrange
        List<ClienteDTO> listaDTO = Arrays.asList(clienteDTOMock);
        when(clienteService.clientesPorNombre("Juan")).thenReturn(listaDTO);

        //2- Act & Assert
        mockMvc.perform(get("/api/clientes/reportes/nombre")
                        .param("nombre", "Juan"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/clientes/reportes/apellido - Buscar por apellido retorna 200")
    public void testClientesPorApellido() throws Exception {
        //1- arrange
        List<ClienteDTO> listaDTO = Arrays.asList(clienteDTOMock);
        when(clienteService.clientesPorApellido("Perez")).thenReturn(listaDTO);

        //2- Act & Assert
        mockMvc.perform(get("/api/clientes/reportes/apellido")
                        .param("apellido", "Perez"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/clientes/reportes/email/{email} - Buscar por email retorna 200")
    public void testClientePorEmail() throws Exception {
        //1- arrange
        when(clienteService.clientePorEmail("juan@example.com")).thenReturn(clienteDTOMock);

        //2- Act & Assert
        mockMvc.perform(get("/api/clientes/reportes/email/juan@example.com"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/clientes/reportes/telefono - Buscar por telefono retorna 200")
    public void testClientesPorTelefono() throws Exception {
        //1- arrange
        List<ClienteDTO> listaDTO = Arrays.asList(clienteDTOMock);
        when(clienteService.clientesPorTelefono("123456789")).thenReturn(listaDTO);

        //2- Act & Assert
        mockMvc.perform(get("/api/clientes/reportes/telefono")
                        .param("telefono", "123456789"))
                .andExpect(status().isOk());
    }

    @Test
    @DisplayName("GET /api/clientes/reportes/sin-direccion - Sin direccion retorna 200")
    public void testClientesSinDireccion() throws Exception {
        //1- arrange
        List<ClienteDTO> listaDTO = Arrays.asList(clienteDTOMock);
        when(clienteService.clientesSinDireccion()).thenReturn(listaDTO);

        //2- Act & Assert
        mockMvc.perform(get("/api/clientes/reportes/sin-direccion"))
                .andExpect(status().isOk());
    }


}