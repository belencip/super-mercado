package cl.duoc.envios_service.client;

import cl.duoc.envios_service.dto.PedidoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "pedidos-service")
public interface PedidoClient {

    @GetMapping("/api/pedidos/{id}")
    PedidoDTO buscarPedido(@PathVariable Long id);

    @GetMapping("/api/pedidos/cliente/{idCliente}")
    List<PedidoDTO> pedidosPorCliente(@PathVariable Long idCliente);
}