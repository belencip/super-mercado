package cl.duoc.carrito_service.service;

import cl.duoc.carrito_service.client.ProductoClient;
import cl.duoc.carrito_service.dto.CarritoDTO;
import cl.duoc.carrito_service.dto.ProductoDTO;
import cl.duoc.carrito_service.exception.RecursoNoEncontradoException;
import cl.duoc.carrito_service.mapper.CarritoMapper;
import cl.duoc.carrito_service.model.Carrito;
import cl.duoc.carrito_service.repository.CarritoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cl.duoc.carrito_service.client.ClienteClient;
import cl.duoc.carrito_service.dto.ClienteDTO;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class CarritoService {

    @Autowired
    private CarritoRepository carritoRepository;

    @Autowired
    private CarritoMapper carritoMapper;

    @Autowired
    private ClienteClient clienteClient;

    @Autowired
    private ProductoClient productoClient;

    public List<Carrito> findAll() {
        return carritoRepository.findAll();
    }

    public Carrito findById(Long id) {
        return carritoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Carrito no encontrado con id: " + id));
    }

    public Carrito save(Carrito carrito) {
        return carritoRepository.save(carrito);
    }

    public Carrito update(Long id, Carrito carrito) {

        Carrito actual = carritoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Carrito no encontrado con id: " + id));

        ProductoDTO producto = productoClient.buscarProducto(carrito.getIdProducto());

        if (producto == null) {
            throw new RecursoNoEncontradoException("Producto no encontrado");
        }

        actual.setIdCliente(carrito.getIdCliente());
        actual.setIdProducto(carrito.getIdProducto());
        actual.setCantidad(carrito.getCantidad());

        int subtotal = producto.getPrecio() * carrito.getCantidad();
        actual.setSubtotal(subtotal);

        return carritoRepository.save(actual);
    }

    public void delete(Long id) {
        if (!carritoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Carrito no encontrado con id: " + id);
        }
        carritoRepository.deleteById(id);
    }

    public CarritoDTO findDTO(Long id) {
        Carrito carrito = findById(id);
        CarritoDTO dto = carritoMapper.toDTO(carrito);
        ClienteDTO cliente =
                clienteClient.buscarCliente(carrito.getIdCliente());
        dto.setNombreCliente(
                cliente.getNombre() + " " + cliente.getApellido()
        );
        return dto;
    }


    public List<CarritoDTO> findDTOList() {

        List<Carrito> carritos = findAll();
        return carritos.stream().map(carrito -> {
            CarritoDTO dto = carritoMapper.toDTO(carrito);
            ClienteDTO cliente =
                    clienteClient.buscarCliente(carrito.getIdCliente());
            dto.setNombreCliente(
                    cliente.getNombre() + " " + cliente.getApellido()
            );
            return dto;
        }).toList();
    }

    public List<Carrito> obtenerCarrito(Long idCliente) {
        return carritoRepository.findByIdCliente(idCliente);
    }

    public Carrito agregarProducto(Long idCliente, CarritoDTO dto) {
        ProductoDTO producto = productoClient.buscarProducto(dto.getIdProducto());
        if (producto == null) {
            throw new RecursoNoEncontradoException("Producto no encontrado");
        }

        int subtotal = producto.getPrecio() * dto.getCantidad();

        Carrito carrito = new Carrito();
        carrito.setIdCliente(idCliente);
        carrito.setIdProducto(dto.getIdProducto());
        carrito.setCantidad(dto.getCantidad());
        carrito.setSubtotal(subtotal);

        carrito.setFechaCreacion(LocalDateTime.now());

        return carritoRepository.save(carrito);
    }

    public void vaciarCarrito(Long idCliente) {
        carritoRepository.deleteByIdCliente(idCliente);
    }

    public Integer calcularSubtotal(Long idCliente) {
        return carritoRepository.findByIdCliente(idCliente)
                .stream()
                .mapToInt(Carrito::getSubtotal)
                .sum();
    }

    public List<CarritoDTO> carritosPorCliente(Long idCliente) {
        return carritoMapper.toDTOList(carritoRepository.findByIdCliente(idCliente));
    }

    public List<CarritoDTO> carritosPorProducto(Long idProducto) {
        return carritoMapper.toDTOList(carritoRepository.findByIdProducto(idProducto));
    }

    public List<CarritoDTO> carritosPorCantidadMayor(Integer cantidad) {
        return carritoMapper.toDTOList(carritoRepository.findByCantidadGreaterThan(cantidad));
    }
}