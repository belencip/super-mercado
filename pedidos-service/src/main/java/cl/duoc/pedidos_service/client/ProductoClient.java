package cl.duoc.pedidos_service.client;
import cl.duoc.pedidos_service.dto.ProductoDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "productos-service")
public interface ProductoClient {
    @GetMapping("/api/productos/{id}")
    ProductoDTO obtenerProductoPorId(
            @PathVariable Long id
    );
}
