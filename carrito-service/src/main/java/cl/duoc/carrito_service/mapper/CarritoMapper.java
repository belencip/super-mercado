package cl.duoc.carrito_service.mapper;

import cl.duoc.carrito_service.dto.CarritoDTO;
import cl.duoc.carrito_service.model.Carrito;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class CarritoMapper {

    public CarritoDTO toDTO(Carrito carrito) {
        if (carrito == null) return null;

        CarritoDTO dto = new CarritoDTO();
        dto.setIdCarrito(carrito.getIdCarrito());
        dto.setIdCliente(carrito.getIdCliente());
        dto.setIdProducto(carrito.getIdProducto());
        dto.setCantidad(carrito.getCantidad());
        dto.setSubtotal(carrito.getSubtotal());
        dto.setFechaCreacion(carrito.getFechaCreacion());

        return dto;
    }

    public List<CarritoDTO> toDTOList(List<Carrito> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}