package cl.duoc.envios_service.service;
import cl.duoc.envios_service.client.ClienteClient;
import cl.duoc.envios_service.client.PedidoClient;
import cl.duoc.envios_service.dto.ClienteDTO;
import cl.duoc.envios_service.dto.EnvioDTO;
import cl.duoc.envios_service.dto.PedidoDTO;
import cl.duoc.envios_service.mapper.EnvioMapper;
import cl.duoc.envios_service.model.Envio;
import cl.duoc.envios_service.repository.EnvioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class EnvioService {

    @Autowired
    private EnvioRepository repository;

    @Autowired
    private PedidoClient pedidoClient;

    @Autowired
    private ClienteClient clienteClient;

    // LISTAR TODOS
    public List<Envio> findAll() {
        return repository.findAll();
    }

    // BUSCAR POR ID
    public Envio findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Envio crearEnvio(Long idPedido) {
        PedidoDTO pedido = pedidoClient.buscarPedido(idPedido);

        if (pedido == null) {
            throw new RuntimeException("Pedido no encontrado");
        }

        // Ya no llama a clientes-service, saca todo del pedido
        Envio envio = new Envio();
        envio.setIdPedido(idPedido);
        envio.setIdCliente(pedido.getClienteId());
        envio.setNombreCliente(pedido.getNombreCliente());
        envio.setDireccionEntrega(pedido.getDireccionEntrega());
        envio.setEstadoEnvio("PENDIENTE");
        envio.setFechaEnvio(LocalDateTime.now());

        return repository.save(envio);
    }

    // ACTUALIZAR ESTADO
    public Envio actualizarEstado(Long id, String estado) {

        Envio envio = findById(id);

        if (envio == null) return null;

        envio.setEstadoEnvio(estado);

        return repository.save(envio);
    }

    // ELIMINAR
    public void delete(Long id) {
        repository.deleteById(id);
    }

    // FILTRAR POR ESTADO
    public List<Envio> porEstado(String estado) {
        return repository.findByEstadoEnvio(estado);
    }

    // FILTRAR POR PEDIDO
    public List<Envio> porPedido(Long idPedido) {
        return repository.findByIdPedido(idPedido);
    }

    // FILTRAR POR CLIENTE (YA TIENE SENTIDO AHORA)
    public List<Envio> porCliente(Long idCliente) {
        return repository.findByIdCliente(idCliente);
    }
}
