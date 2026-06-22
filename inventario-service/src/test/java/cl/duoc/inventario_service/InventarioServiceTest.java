package cl.duoc.inventario_service;

import cl.duoc.inventario_service.client.ProductoClient;
import cl.duoc.inventario_service.dto.InventarioDTO;
import cl.duoc.inventario_service.dto.ProductoDTO;
import cl.duoc.inventario_service.exception.StockInsuficienteException;
import cl.duoc.inventario_service.mapper.InventarioMapper;
import cl.duoc.inventario_service.model.Inventario;
import cl.duoc.inventario_service.repository.InventarioRepository;
import cl.duoc.inventario_service.service.InventarioService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.test.util.ReflectionTestUtils;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
@DisplayName("Pruebas unitarias en InventarioService")
public class InventarioServiceTest {

    @Mock
    private InventarioRepository inventarioRepository;

    @Mock
    private InventarioMapper inventarioMapper;

    @Mock
    private ProductoClient productoClient;

    @InjectMocks
    private InventarioService inventarioService;

    private Inventario inventarioMock;
    private InventarioDTO inventarioDTOMock;
    private ProductoDTO productoDTOMock;

    @BeforeEach
    public void setUp() {
        inventarioMock = new Inventario();
        inventarioMock.setIdInventario(1L);
        inventarioMock.setProductoId(100L);
        inventarioMock.setCantidadDisponible(20);

        inventarioDTOMock = new InventarioDTO();
        inventarioDTOMock.setIdInventario(1L);
        inventarioDTOMock.setProductoId(100L);
        inventarioDTOMock.setCantidadDisponible(20);

        productoDTOMock = new ProductoDTO();
        productoDTOMock.setIdProducto(100L);
        productoDTOMock.setNombre("Leche");

        // Inyecta productoClient manualmente porque el constructor no lo tiene
        ReflectionTestUtils.setField(inventarioService, "productoClient", productoClient);
    }

    @Test
    @DisplayName("Debe listar todo el inventario")
    public void testFindAll() {
        //1- arrange
        when(inventarioRepository.findAll()).thenReturn(Arrays.asList(inventarioMock));

        //2- Act
        List<Inventario> resultado = inventarioService.findAll();

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals(100L, resultado.get(0).getProductoId());
    }

    @Test
    @DisplayName("Debe buscar inventario por id")
    public void testFindById() {
        //1- arrange
        when(inventarioRepository.findById(1L)).thenReturn(Optional.of(inventarioMock));

        //2- Act
        Inventario resultado = inventarioService.findById(1L);

        //3- Assert
        assertEquals(1L, resultado.getIdInventario());
        assertEquals(20, resultado.getCantidadDisponible());
    }

    @Test
    @DisplayName("Debe retornar null si inventario no existe")
    public void testFindByIdNoExiste() {
        //1- arrange
        when(inventarioRepository.findById(99L)).thenReturn(Optional.empty());

        //2- Act
        Inventario resultado = inventarioService.findById(99L);

        //3- Assert
        assertNull(resultado);
    }

    @Test
    @DisplayName("Debe guardar inventario con producto existente")
    public void testSave() {
        //1- arrange
        when(productoClient.buscarProducto(100L)).thenReturn(productoDTOMock);
        when(inventarioRepository.save(any(Inventario.class))).thenReturn(inventarioMock);

        Inventario nuevo = new Inventario();
        nuevo.setProductoId(100L);
        nuevo.setCantidadDisponible(20);

        //2- Act
        Inventario resultado = inventarioService.save(nuevo);

        //3- Assert
        assertEquals(1L, resultado.getIdInventario());
    }

    @Test
    @DisplayName("Debe lanzar excepcion si producto no existe al guardar")
    public void testSaveProductoNoExiste() {
        //1- arrange
        when(productoClient.buscarProducto(99L)).thenReturn(null);

        Inventario nuevo = new Inventario();
        nuevo.setProductoId(99L);
        nuevo.setCantidadDisponible(20);

        //2- Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            inventarioService.save(nuevo);
        });

        assertEquals("Producto no existe", exception.getMessage());
    }

    @Test
    @DisplayName("Debe actualizar inventario existente")
    public void testUpdate() {
        //1- arrange
        when(productoClient.buscarProducto(100L)).thenReturn(productoDTOMock);
        when(inventarioRepository.findById(1L)).thenReturn(Optional.of(inventarioMock));
        when(inventarioRepository.save(any(Inventario.class))).thenReturn(inventarioMock);

        Inventario datosNuevos = new Inventario();
        datosNuevos.setProductoId(100L);
        datosNuevos.setCantidadDisponible(50);

        //2- Act
        Inventario resultado = inventarioService.update(1L, datosNuevos);

        //3- Assert
        assertEquals(50, resultado.getCantidadDisponible());
    }

    @Test
    @DisplayName("Debe lanzar excepcion si producto no existe al actualizar")
    public void testUpdateProductoNoExiste() {
        //1- arrange
        when(productoClient.buscarProducto(99L)).thenReturn(null);

        Inventario datosNuevos = new Inventario();
        datosNuevos.setProductoId(99L);
        datosNuevos.setCantidadDisponible(50);

        //2- Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            inventarioService.update(1L, datosNuevos);
        });

        assertEquals("Producto no existe", exception.getMessage());
    }

    @Test
    @DisplayName("Debe eliminar inventario")
    public void testDelete() {
        //1- arrange
        doNothing().when(inventarioRepository).deleteById(1L);

        //2- Act
        inventarioService.delete(1L);

        //3- Assert
        verify(inventarioRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Debe retornar inventario en formato DTO por id")
    public void testFindDTO() {
        //1- arrange
        when(inventarioRepository.findById(1L)).thenReturn(Optional.of(inventarioMock));
        when(inventarioMapper.toDTO(inventarioMock)).thenReturn(inventarioDTOMock);

        //2- Act
        InventarioDTO resultado = inventarioService.findDTO(1L);

        //3- Assert
        assertEquals(1L, resultado.getIdInventario());
    }

    @Test
    @DisplayName("Debe retornar lista de inventario en formato DTO")
    public void testFindDTOList() {
        //1- arrange
        List<Inventario> lista = Arrays.asList(inventarioMock);
        List<InventarioDTO> listaDTO = Arrays.asList(inventarioDTOMock);

        when(inventarioRepository.findAll()).thenReturn(lista);
        when(inventarioMapper.toDTOList(lista)).thenReturn(listaDTO);

        //2- Act
        List<InventarioDTO> resultado = inventarioService.findDTOList();

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals(100L, resultado.get(0).getProductoId());
    }

    @Test
    @DisplayName("Debe buscar inventario por producto")
    public void testBuscarPorProducto() {
        //1- arrange
        when(inventarioRepository.findByProductoId(100L)).thenReturn(Optional.of(inventarioMock));

        //2- Act
        Inventario resultado = inventarioService.buscarPorProducto(100L);

        //3- Assert
        assertEquals(1L, resultado.getIdInventario());
    }

    @Test
    @DisplayName("Debe retornar null si producto no tiene inventario")
    public void testBuscarPorProductoNoExiste() {
        //1- arrange
        when(inventarioRepository.findByProductoId(99L)).thenReturn(Optional.empty());

        //2- Act
        Inventario resultado = inventarioService.buscarPorProducto(99L);

        //3- Assert
        assertNull(resultado);
    }

    @Test
    @DisplayName("Debe filtrar inventario con bajo stock")
    public void testBajoStock() {
        //1- arrange
        when(inventarioRepository.findByCantidadDisponibleLessThanEqual(30)).thenReturn(Arrays.asList(inventarioMock));

        //2- Act
        List<Inventario> resultado = inventarioService.bajoStock(30);

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals(20, resultado.get(0).getCantidadDisponible());
    }

    @Test
    @DisplayName("Debe reservar stock correctamente")
    public void testReservarStock() {
        //1- arrange
        when(inventarioRepository.findByProductoId(100L)).thenReturn(Optional.of(inventarioMock));
        when(inventarioRepository.save(any(Inventario.class))).thenReturn(inventarioMock);

        //2- Act
        inventarioService.reservarStock(100L, 5);

        //3- Assert
        assertEquals(15, inventarioMock.getCantidadDisponible());
    }

    @Test
    @DisplayName("Debe lanzar excepcion si stock es insuficiente")
    public void testReservarStockInsuficiente() {
        //1- arrange
        when(inventarioRepository.findByProductoId(100L)).thenReturn(Optional.of(inventarioMock));

        //2- Act & Assert
        Exception exception = assertThrows(StockInsuficienteException.class, () -> {
            inventarioService.reservarStock(100L, 100);
        });

        assertTrue(exception.getMessage().contains("Stock insuficiente"));
    }

    @Test
    @DisplayName("Debe lanzar excepcion si inventario no existe al reservar")
    public void testReservarStockInventarioNoExiste() {
        //1- arrange
        when(inventarioRepository.findByProductoId(99L)).thenReturn(Optional.empty());

        //2- Act & Assert
        Exception exception = assertThrows(RuntimeException.class, () -> {
            inventarioService.reservarStock(99L, 5);
        });

        assertTrue(exception.getMessage().contains("Inventario no encontrado"));
    }
}