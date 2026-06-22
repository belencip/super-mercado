package cl.duoc.clientes_service;

import cl.duoc.clientes_service.dto.ClienteDTO;
import cl.duoc.clientes_service.exception.RecursoNoEncontradoException;
import cl.duoc.clientes_service.mapper.ClienteMapper;
import cl.duoc.clientes_service.model.Cliente;
import cl.duoc.clientes_service.repository.ClienteRepository;
import cl.duoc.clientes_service.service.ClienteService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias en ClienteService")
public class ClienteServiceTest {

    @Mock
    private ClienteRepository clienteRepository;

    @Mock
    private ClienteMapper clienteMapper;

    @InjectMocks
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
    @DisplayName("Debe listar todos los clientes")
    public void testFindAll() {
        //1- arrange
        when(clienteRepository.findAll()).thenReturn(Arrays.asList(clienteMock));

        //2- Act
        List<Cliente> resultado = clienteService.findAll();

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals("Juan", resultado.get(0).getNombre());
    }

    @Test
    @DisplayName("Debe buscar cliente por id")
    public void testFindById() {
        //1- arrange
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(clienteMock));

        //2- Act
        Cliente resultado = clienteService.findById(1L);

        //3- Assert
        assertEquals(1L, resultado.getIdCliente());
        assertEquals("Juan", resultado.getNombre());
    }

    @Test
    @DisplayName("Debe lanzar excepcion si cliente no existe al buscar por id")
    public void testFindByIdNoExiste() {
        //1- arrange
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        //2- Act & Assert
        Exception exception = assertThrows(RecursoNoEncontradoException.class, () -> {
            clienteService.findById(99L);
        });

        assertTrue(exception.getMessage().contains("Cliente no encontrado"));
    }

    @Test
    @DisplayName("Debe guardar un cliente")
    public void testSave() {
        //1- arrange
        when(clienteRepository.save(clienteMock)).thenReturn(clienteMock);

        //2- Act
        Cliente resultado = clienteService.save(clienteMock);

        //3- Assert
        assertEquals(1L, resultado.getIdCliente());
    }

    @Test
    @DisplayName("Debe actualizar un cliente existente")
    public void testUpdate() {
        //1- arrange
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(clienteMock));
        when(clienteRepository.save(any(Cliente.class))).thenReturn(clienteMock);

        Cliente datosNuevos = new Cliente();
        datosNuevos.setNombre("Pedro");
        datosNuevos.setApellido("Gomez");
        datosNuevos.setEmail("pedro@example.com");
        datosNuevos.setTelefono("987654321");
        datosNuevos.setDireccion("Av. Siempre Viva 742");

        //2- Act
        Cliente resultado = clienteService.update(1L, datosNuevos);

        //3- Assert
        assertEquals("Pedro", resultado.getNombre());
    }

    @Test
    @DisplayName("Debe lanzar excepcion si cliente no existe al actualizar")
    public void testUpdateNoExiste() {
        //1- arrange
        when(clienteRepository.findById(99L)).thenReturn(Optional.empty());

        //2- Act & Assert
        assertThrows(RecursoNoEncontradoException.class, () -> {
            clienteService.update(99L, clienteMock);
        });
    }

    @Test
    @DisplayName("Debe eliminar un cliente existente")
    public void testDelete() {
        //1- arrange
        when(clienteRepository.existsById(1L)).thenReturn(true);
        doNothing().when(clienteRepository).deleteById(1L);

        //2- Act
        clienteService.delete(1L);

        //3- Assert
        verify(clienteRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Debe lanzar excepcion si cliente no existe al eliminar")
    public void testDeleteNoExiste() {
        //1- arrange
        when(clienteRepository.existsById(99L)).thenReturn(false);

        //2- Act & Assert
        assertThrows(RecursoNoEncontradoException.class, () -> {
            clienteService.delete(99L);
        });
    }

    @Test
    @DisplayName("Debe retornar cliente en formato DTO por id")
    public void testFindDTO() {
        //1- arrange
        when(clienteRepository.findById(1L)).thenReturn(Optional.of(clienteMock));
        when(clienteMapper.toDTO(clienteMock)).thenReturn(clienteDTOMock);

        //2- Act
        ClienteDTO resultado = clienteService.findDTO(1L);

        //3- Assert
        assertEquals(1L, resultado.getIdCliente());
        assertEquals("Juan", resultado.getNombre());
    }

    @Test
    @DisplayName("Debe retornar lista de clientes en formato DTO")
    public void testFindDTOList() {
        //1- arrange
        List<Cliente> lista = Arrays.asList(clienteMock);
        List<ClienteDTO> listaDTO = Arrays.asList(clienteDTOMock);

        when(clienteRepository.findAll()).thenReturn(lista);
        when(clienteMapper.toDTOList(lista)).thenReturn(listaDTO);

        //2- Act
        List<ClienteDTO> resultado = clienteService.findDTOList();

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals("Juan", resultado.get(0).getNombre());
    }

    @Test
    @DisplayName("Debe buscar clientes por nombre")
    public void testClientesPorNombre() {
        //1- arrange
        List<Cliente> lista = Arrays.asList(clienteMock);
        List<ClienteDTO> listaDTO = Arrays.asList(clienteDTOMock);

        when(clienteRepository.findByNombreContainingIgnoreCase("Juan")).thenReturn(lista);
        when(clienteMapper.toDTOList(lista)).thenReturn(listaDTO);

        //2- Act
        List<ClienteDTO> resultado = clienteService.clientesPorNombre("Juan");

        //3- Assert
        assertEquals(1, resultado.size());
    }

    @Test
    @DisplayName("Debe buscar clientes por apellido")
    public void testClientesPorApellido() {
        //1- arrange
        List<Cliente> lista = Arrays.asList(clienteMock);
        List<ClienteDTO> listaDTO = Arrays.asList(clienteDTOMock);

        when(clienteRepository.findByApellidoContainingIgnoreCase("Perez")).thenReturn(lista);
        when(clienteMapper.toDTOList(lista)).thenReturn(listaDTO);

        //2- Act
        List<ClienteDTO> resultado = clienteService.clientesPorApellido("Perez");

        //3- Assert
        assertEquals(1, resultado.size());
    }

    @Test
    @DisplayName("Debe buscar cliente por email")
    public void testClientePorEmail() {
        //1- arrange
        when(clienteRepository.findByEmail("juan@example.com")).thenReturn(Optional.of(clienteMock));
        when(clienteMapper.toDTO(clienteMock)).thenReturn(clienteDTOMock);

        //2- Act
        ClienteDTO resultado = clienteService.clientePorEmail("juan@example.com");

        //3- Assert
        assertEquals(1L, resultado.getIdCliente());
    }

    @Test
    @DisplayName("Debe lanzar excepcion si email no existe")
    public void testClientePorEmailNoExiste() {
        //1- arrange
        when(clienteRepository.findByEmail("no@existe.com")).thenReturn(Optional.empty());

        //2- Act & Assert
        assertThrows(RecursoNoEncontradoException.class, () -> {
            clienteService.clientePorEmail("no@existe.com");
        });
    }

    @Test
    @DisplayName("Debe buscar clientes por telefono")
    public void testClientesPorTelefono() {
        //1- arrange
        List<Cliente> lista = Arrays.asList(clienteMock);
        List<ClienteDTO> listaDTO = Arrays.asList(clienteDTOMock);

        when(clienteRepository.findByTelefonoContaining("123456789")).thenReturn(lista);
        when(clienteMapper.toDTOList(lista)).thenReturn(listaDTO);

        //2- Act
        List<ClienteDTO> resultado = clienteService.clientesPorTelefono("123456789");

        //3- Assert
        assertEquals(1, resultado.size());
    }

    @Test
    @DisplayName("Debe buscar clientes sin direccion")
    public void testClientesSinDireccion() {
        //1- arrange
        List<Cliente> lista = Arrays.asList(clienteMock);
        List<ClienteDTO> listaDTO = Arrays.asList(clienteDTOMock);

        when(clienteRepository.findByDireccionIsNull()).thenReturn(lista);
        when(clienteMapper.toDTOList(lista)).thenReturn(listaDTO);

        //2- Act
        List<ClienteDTO> resultado = clienteService.clientesSinDireccion();

        //3- Assert
        assertEquals(1, resultado.size());
    }
}