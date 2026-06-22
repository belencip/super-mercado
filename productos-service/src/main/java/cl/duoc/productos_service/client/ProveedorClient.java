package cl.duoc.productos_service.client;

import cl.duoc.productos_service.dto.ProveedorDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name = "proveedores-service", url = "http://localhost:8082")
public interface ProveedorClient {
    @GetMapping("/api/proveedores/listado/{id}")
    ProveedorDTO buscarProveedor(@PathVariable Long id);

}

