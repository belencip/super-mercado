package cl.duoc.productos_service.repository;

import cl.duoc.productos_service.model.Producto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ProductoRepository extends JpaRepository<Producto, Long> {

    Optional<Producto> findByNombre(String nombre);

    List<Producto> findByCategoriaIgnoreCase(String categoria);

    List<Producto> findByNombreContainingIgnoreCase(String nombre);

    List<Producto> findByPrecioBetween(Integer min, Integer max);

    List<Producto> findByIdProveedor(Long idProveedor);

    List<Producto> findByCategoriaIgnoreCaseAndPrecioGreaterThanEqual(String categoria, Integer min);
}