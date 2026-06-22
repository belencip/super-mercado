package cl.duoc.pedidos_service.repository;

import cl.duoc.pedidos_service.model.Pedido;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDateTime;
import java.util.List;

public interface PedidoRepository extends JpaRepository<Pedido, Long>{
    List<Pedido> findByEstado(String estado);

    List<Pedido> findByClienteId(Long clienteId);

    List<Pedido> findByFechaPedidoBetween(
            LocalDateTime inicio,
            LocalDateTime fin
    );
}
