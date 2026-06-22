package cl.duoc.envios_service;

import cl.duoc.envios_service.client.ClienteClient;
import cl.duoc.envios_service.client.PedidoClient;
import cl.duoc.envios_service.dto.ClienteDTO;
import cl.duoc.envios_service.dto.PedidoDTO;
import cl.duoc.envios_service.model.Envio;
import cl.duoc.envios_service.repository.EnvioRepository;
import cl.duoc.envios_service.service.EnvioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias en EnvioService")
public class EnvioServiceTest {

    @Mock
    private EnvioRepository envioRepository;

    @Mock
    private PedidoClient pedidoClient;

    @Mock
    private ClienteClient clienteClient;

    @InjectMocks
    private EnvioService envioService;

    private Envio envioMock;
    private PedidoDTO pedidoDTOMock;
    private ClienteDTO clienteDTOMock;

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

        pedidoDTOMock = new PedidoDTO();
        pedidoDTOMock.setIdPedido(10L);
        pedidoDTOMock.setIdCliente(5L);

        clienteDTOMock = new ClienteDTO();
        clienteDTOMock.setIdCliente(5L);
        clienteDTOMock.setNombre("Juan Perez");
        clienteDTOMock.setDireccion("Calle Falsa 123");
    }

    @Test
    @DisplayName("Debe listar todos los envios")
    public void testFindAll() {
        //1- arrange
        when(envioRepository.findAll()).thenReturn(Arrays.asList(envioMock));

        //2- Act
        List<Envio> resultado = envioService.findAll();

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals("PENDIENTE", resultado.get(0).getEstadoEnvio());
    }

    @Test
    @DisplayName("Debe buscar envio por id")
    public void testFindById() {
        //1- arrange
        when(envioRepository.findById(1L)).thenReturn(Optional.of(envioMock));

        //2- Act
        Envio resultado = envioService.findById(1L);

        //3- Assert
        assertEquals(1L, resultado.getIdEnvio());
        assertEquals("PENDIENTE", resultado.getEstadoEnvio());
    }

    @Test
    @DisplayName("Debe retornar null si envio no existe")
    public void testFindByIdNoExiste() {
        //1- arrange
        when(envioRepository.findById(99L)).thenReturn(Optional.empty());

        //2- Act
        Envio resultado = envioService.findById(99L);

        //3- Assert
        assertNull(resultado);
    }

    @Test
    @DisplayName("Debe crear envio desde pedido")
    public void testCrearEnvio() {
        //1- arrange
        when(pedidoClient.buscarPedido(10L)).thenReturn(pedidoDTOMock);
        when(clienteClient.buscarCliente(5L)).thenReturn(clienteDTOMock);
        when(envioRepository.save(any(Envio.class))).thenReturn(envioMock);

        //2- Act
        Envio resultado = envioService.crearEnvio(10L);

        //3- Assert
        assertEquals(1L, resultado.getIdEnvio());
        assertEquals("PENDIENTE", resultado.getEstadoEnvio());
    }

    @Test
    @DisplayName("Debe lanzar excepcion si pedido no existe al crear envio")
    public void testCrearEnvioPedidoNoExiste() {
        //1- arrange
        when(pedidoClient.buscarPedido(99L)).thenReturn(null);

        //2- Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            envioService.crearEnvio(99L);
        });

        assertEquals("Pedido no encontrado", exception.getMessage());
    }

    @Test
    @DisplayName("Debe lanzar excepcion si cliente no existe al crear envio")
    public void testCrearEnvioClienteNoExiste() {
        //1- arrange
        when(pedidoClient.buscarPedido(10L)).thenReturn(pedidoDTOMock);
        when(clienteClient.buscarCliente(5L)).thenReturn(null);

        //2- Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            envioService.crearEnvio(10L);
        });

        assertEquals("Cliente no encontrado", exception.getMessage());
    }

    @Test
    @DisplayName("Debe actualizar estado de envio")
    public void testActualizarEstado() {
        //1- arrange
        when(envioRepository.findById(1L)).thenReturn(Optional.of(envioMock));
        when(envioRepository.save(any(Envio.class))).thenReturn(envioMock);

        //2- Act
        Envio resultado = envioService.actualizarEstado(1L, "ENTREGADO");

        //3- Assert
        assertEquals("ENTREGADO", resultado.getEstadoEnvio());
    }

    @Test
    @DisplayName("Debe retornar null si envio no existe al actualizar estado")
    public void testActualizarEstadoNoExiste() {
        //1- arrange
        when(envioRepository.findById(99L)).thenReturn(Optional.empty());

        //2- Act
        Envio resultado = envioService.actualizarEstado(99L, "ENTREGADO");

        //3- Assert
        assertNull(resultado);
    }

    @Test
    @DisplayName("Debe eliminar envio")
    public void testDelete() {
        //1- arrange
        doNothing().when(envioRepository).deleteById(1L);

        //2- Act
        envioService.delete(1L);

        //3- Assert
        verify(envioRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Debe filtrar envios por estado")
    public void testPorEstado() {
        //1- arrange
        when(envioRepository.findByEstadoEnvio("PENDIENTE")).thenReturn(Arrays.asList(envioMock));

        //2- Act
        List<Envio> resultado = envioService.porEstado("PENDIENTE");

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals("PENDIENTE", resultado.get(0).getEstadoEnvio());
    }

    @Test
    @DisplayName("Debe filtrar envios por pedido")
    public void testPorPedido() {
        //1- arrange
        when(envioRepository.findByIdPedido(10L)).thenReturn(Arrays.asList(envioMock));

        //2- Act
        List<Envio> resultado = envioService.porPedido(10L);

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals(10L, resultado.get(0).getIdPedido());
    }

    @Test
    @DisplayName("Debe filtrar envios por cliente")
    public void testPorCliente() {
        //1- arrange
        when(envioRepository.findByIdCliente(5L)).thenReturn(Arrays.asList(envioMock));

        //2- Act
        List<Envio> resultado = envioService.porCliente(5L);

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals(5L, resultado.get(0).getIdCliente());
    }
}