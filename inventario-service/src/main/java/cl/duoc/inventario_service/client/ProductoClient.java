package cl.duoc.inventario_service.client;

import cl.duoc.inventario_service.dto.ProductoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "productos-service")
public interface ProductoClient {
    @GetMapping("/api/productos/{id}")
    ProductoDTO buscarProducto(@PathVariable Long id);
}