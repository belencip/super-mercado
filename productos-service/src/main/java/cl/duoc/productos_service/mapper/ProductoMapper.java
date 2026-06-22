package cl.duoc.productos_service.mapper;

import cl.duoc.productos_service.dto.ProductoDTO;
import cl.duoc.productos_service.model.Producto;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProductoMapper {

    public ProductoDTO toDTO(Producto p) {
        if (p == null) return null;
        ProductoDTO dto = new ProductoDTO();
        dto.setIdProducto(p.getIdProducto());
        dto.setNombre(p.getNombre());
        dto.setCategoria(p.getCategoria());
        dto.setPrecio(p.getPrecio());

        dto.setIdProveedor(p.getIdProveedor());
        return dto;
    }

    public List<ProductoDTO> toDTOList(List<Producto> listado) {
        return listado.stream().map(this::toDTO).toList();
    }
}