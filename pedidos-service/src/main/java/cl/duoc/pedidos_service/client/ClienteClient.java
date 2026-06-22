package cl.duoc.pedidos_service.client;

import cl.duoc.pedidos_service.dto.ClienteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

@FeignClient(name = "clientes-service")
public interface ClienteClient {
    @GetMapping("/api/clientes/findAll")
    public List<ClienteDTO> listarCliente();

    @GetMapping("/api/clientes/listado/{id}")
    ClienteDTO obtenerClientePorId(@PathVariable Long id);
}
