package cl.duoc.pedidos_service.service;

import cl.duoc.pedidos_service.client.ClienteClient;
import cl.duoc.pedidos_service.client.ProductoClient;
import cl.duoc.pedidos_service.dto.ClienteDTO;
import cl.duoc.pedidos_service.dto.PedidoDTO;
import cl.duoc.pedidos_service.dto.ProductoDTO;
import cl.duoc.pedidos_service.exception.PedidoNotFoundException;
import cl.duoc.pedidos_service.mapper.PedidoMapper;
import cl.duoc.pedidos_service.model.Pedido;
import cl.duoc.pedidos_service.repository.PedidoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class PedidoService {

    @Autowired
    private  PedidoRepository pedidoRepository;

    @Autowired
    private ProductoClient productoClient;

    @Autowired
    private  ClienteClient clienteClient;

    @Autowired
    private  PedidoMapper mapper;

    public PedidoService(PedidoRepository repository,
                         ProductoClient inventarioClient,
                         ClienteClient clienteClient,
                         PedidoMapper mapper) {
        this.pedidoRepository = repository;
        this.productoClient = inventarioClient;
        this.clienteClient = clienteClient;
        this.mapper = mapper;
    }

    public List<Pedido> findAll() {
        return pedidoRepository.findAll();
    }

    public Pedido findById(Long id) {
        return pedidoRepository.findById(id).orElse(null);
    }

    public Pedido crearPedido(Pedido pedido) {

        // Obtener cliente
        ClienteDTO cliente = clienteClient.obtenerClientePorId(pedido.getClienteId());
        if (cliente == null) {
            throw new PedidoNotFoundException("Cliente no encontrado");
        }

        // Guardar datos del cliente en el pedido ← NUEVO
        pedido.setNombreCliente(cliente.getNombre());        // o cliente.getNombreCompleto()
        pedido.setDireccionEntrega(cliente.getDireccion());  // ← NUEVO

        // Obtener producto
        ProductoDTO producto = productoClient.obtenerProductoPorId(pedido.getProductoId());

        Integer total = producto.getPrecio() * pedido.getCantidad();
        pedido.setTotal(total);

        // Estado
        if (pedido.getPagado() != null && pedido.getPagado()) {
            pedido.setEstado("COMPLETADO");
        } else {
            pedido.setEstado("INCOMPLETO");
        }

        pedido.setFechaPedido(LocalDateTime.now());
        // Guardar
        return pedidoRepository.save(pedido);
    }


    public Pedido actualizarEstado(Long id, String estado) {
        Pedido pedido = findById(id);
        if (pedido == null) return null;

        pedido.setEstado(estado);
        return pedidoRepository.save(pedido);
    }

    public void delete(Long id) {
        pedidoRepository.deleteById(id);
    }

    public PedidoDTO findDTO(Long id) {
        return mapper.toDTO(findById(id));
    }

    public List<PedidoDTO> findDTOList() {
        return mapper.toDTOList(findAll());
    }

    public List<Pedido> porEstado(String estado) {
        return pedidoRepository.findByEstado(estado);
    }

    public List<Pedido> porCliente(Long clienteId) {
        return pedidoRepository.findByClienteId(clienteId);
    }

    public List<Pedido> porFechas(LocalDateTime inicio, LocalDateTime fin) {
        return pedidoRepository.findByFechaPedidoBetween(inicio, fin);
    }
}