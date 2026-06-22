package cl.duoc.notificaciones_service;

import cl.duoc.notificaciones_service.dto.NotificacionDTO;
import cl.duoc.notificaciones_service.mapper.NotificacionMapper;
import cl.duoc.notificaciones_service.model.Notificacion;
import cl.duoc.notificaciones_service.repository.NotificacionRepository;
import cl.duoc.notificaciones_service.service.NotificacionService;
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
@DisplayName("Pruebas unitarias en NotificacionService")
public class NotificacionesServiceTest {

    @Mock
    private NotificacionRepository notificacionRepository;

    @Mock
    private NotificacionMapper notificacionMapper;

    @InjectMocks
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
    @DisplayName("Debe listar todas las notificaciones")
    public void testFindAll() {
        //1- arrange
        when(notificacionRepository.findAll()).thenReturn(Arrays.asList(notificacionMock));

        //2- Act
        List<Notificacion> resultado = notificacionService.findAll();

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals("EMAIL", resultado.get(0).getTipo());
    }

    @Test
    @DisplayName("Debe buscar notificacion por id")
    public void testFindById() {
        //1- arrange
        when(notificacionRepository.findById(1L)).thenReturn(Optional.of(notificacionMock));

        //2- Act
        Notificacion resultado = notificacionService.findById(1L);

        //3- Assert
        assertEquals(1L, resultado.getIdNotificacion());
        assertEquals("ENVIADO", resultado.getEstado());
    }

    @Test
    @DisplayName("Debe retornar null si notificacion no existe")
    public void testFindByIdNoExiste() {
        //1- arrange
        when(notificacionRepository.findById(99L)).thenReturn(Optional.empty());

        //2- Act
        Notificacion resultado = notificacionService.findById(99L);

        //3- Assert
        assertNull(resultado);
    }

    @Test
    @DisplayName("Debe guardar una notificacion con fecha y estado por defecto")
    public void testSave() {
        //1- arrange
        Notificacion nueva = new Notificacion();
        nueva.setIdCliente(5L);
        nueva.setTipo("EMAIL");
        nueva.setMensaje("Su pedido fue enviado");

        when(notificacionRepository.save(any(Notificacion.class))).thenReturn(notificacionMock);

        //2- Act
        Notificacion resultado = notificacionService.save(nueva);

        //3- Assert
        assertEquals("ENVIADO", resultado.getEstado());
        assertNotNull(resultado.getFechaEnvio());
    }

    @Test
    @DisplayName("Debe eliminar una notificacion")
    public void testDelete() {
        //1- arrange
        doNothing().when(notificacionRepository).deleteById(1L);

        //2- Act
        notificacionService.delete(1L);

        //3- Assert
        verify(notificacionRepository, times(1)).deleteById(1L);
    }

    @Test
    @DisplayName("Debe filtrar notificaciones por cliente")
    public void testPorCliente() {
        //1- arrange
        when(notificacionRepository.findByIdCliente(5L)).thenReturn(Arrays.asList(notificacionMock));

        //2- Act
        List<Notificacion> resultado = notificacionService.porCliente(5L);

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals(5L, resultado.get(0).getIdCliente());
    }

    @Test
    @DisplayName("Debe filtrar notificaciones por tipo")
    public void testPorTipo() {
        //1- arrange
        when(notificacionRepository.findByTipo("EMAIL")).thenReturn(Arrays.asList(notificacionMock));

        //2- Act
        List<Notificacion> resultado = notificacionService.porTipo("EMAIL");

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals("EMAIL", resultado.get(0).getTipo());
    }

    @Test
    @DisplayName("Debe filtrar notificaciones por estado")
    public void testPorEstado() {
        //1- arrange
        when(notificacionRepository.findByEstado("ENVIADO")).thenReturn(Arrays.asList(notificacionMock));

        //2- Act
        List<Notificacion> resultado = notificacionService.porEstado("ENVIADO");

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals("ENVIADO", resultado.get(0).getEstado());
    }

    @Test
    @DisplayName("Debe retornar notificacion en formato DTO por id")
    public void testFindDTO() {
        //1- arrange
        when(notificacionRepository.findById(1L)).thenReturn(Optional.of(notificacionMock));
        when(notificacionMapper.toDTO(notificacionMock)).thenReturn(notificacionDTOMock);

        //2- Act
        NotificacionDTO resultado = notificacionService.findDTO(1L);

        //3- Assert
        assertEquals(1L, resultado.getIdNotificacion());
        assertEquals("EMAIL", resultado.getTipo());
    }

    @Test
    @DisplayName("Debe retornar lista de notificaciones en formato DTO")
    public void testFindDTOList() {
        //1- arrange
        List<Notificacion> lista = Arrays.asList(notificacionMock);
        List<NotificacionDTO> listaDTO = Arrays.asList(notificacionDTOMock);

        when(notificacionRepository.findAll()).thenReturn(lista);
        when(notificacionMapper.toDTOList(lista)).thenReturn(listaDTO);

        //2- Act
        List<NotificacionDTO> resultado = notificacionService.findDTOList();

        //3- Assert
        assertEquals(1, resultado.size());
        assertEquals("EMAIL", resultado.get(0).getTipo());
    }
}