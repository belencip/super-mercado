package cl.duoc.envios_service.client;


import cl.duoc.envios_service.dto.ClienteDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.util.List;

@FeignClient(name = "clientes-service")
public interface ClienteClient {
    @GetMapping("/api/clientes/{id}")
    ClienteDTO buscarCliente(@PathVariable Long id);
}
