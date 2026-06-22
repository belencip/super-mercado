package cl.duoc.inventario_service.mapper;

import cl.duoc.inventario_service.dto.InventarioDTO;
import cl.duoc.inventario_service.model.Inventario;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class InventarioMapper {

    public InventarioDTO toDTO(Inventario inventario) {
        if (inventario == null) return null;

        InventarioDTO dto = new InventarioDTO();
        dto.setIdInventario(inventario.getIdInventario());
        dto.setProductoId(inventario.getProductoId());
        dto.setCantidadDisponible(inventario.getCantidadDisponible());
        return dto;
    }

    public Inventario toEntity(InventarioDTO dto) {
        if (dto == null) return null;

        Inventario entity = new Inventario();
        entity.setIdInventario(dto.getIdInventario());
        entity.setProductoId(dto.getProductoId());
        entity.setCantidadDisponible(dto.getCantidadDisponible());
        return entity;
    }

    public List<InventarioDTO> toDTOList(List<Inventario> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}