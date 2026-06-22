package cl.duoc.carrito_service.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "inventario-service")
public interface InventarioClient {
    @GetMapping("/api/inventario/producto/{id}")
    Object buscarPorProducto(@PathVariable Long id);
}