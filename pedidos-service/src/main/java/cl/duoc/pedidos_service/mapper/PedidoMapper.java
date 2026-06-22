package cl.duoc.pedidos_service.mapper;

import cl.duoc.pedidos_service.dto.PedidoDTO;
import cl.duoc.pedidos_service.model.Pedido;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class PedidoMapper {

    public PedidoDTO toDTO(Pedido pedido) {
        if (pedido == null) return null;

        PedidoDTO dto = new PedidoDTO();
        dto.setIdPedido(pedido.getIdPedido());
        dto.setClienteId(pedido.getClienteId());
        dto.setProductoId(pedido.getProductoId());
        dto.setCantidad(pedido.getCantidad());
        dto.setTotal(pedido.getTotal());
        dto.setEstado(pedido.getEstado());
        dto.setPagado(pedido.getPagado());
        dto.setFechaPedido(pedido.getFechaPedido());

        return dto;
    }

    public Pedido toEntity(PedidoDTO dto) {
        if (dto == null) return null;

        Pedido entity = new Pedido();
        entity.setIdPedido(dto.getIdPedido());
        entity.setClienteId(dto.getClienteId());
        entity.setProductoId(dto.getProductoId());
        entity.setCantidad(dto.getCantidad());
        entity.setTotal(dto.getTotal());
        entity.setEstado(dto.getEstado());
        entity.setPagado(dto.getPagado());
        entity.setFechaPedido(dto.getFechaPedido());

        return entity;
    }

    public List<PedidoDTO> toDTOList(List<Pedido> listado) {
        return listado.stream()
                .map(this::toDTO)
                .toList();
    }
}