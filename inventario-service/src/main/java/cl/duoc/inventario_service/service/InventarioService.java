package cl.duoc.inventario_service.service;

import cl.duoc.inventario_service.client.ProductoClient;
import cl.duoc.inventario_service.dto.InventarioDTO;
import cl.duoc.inventario_service.dto.ProductoDTO;
import cl.duoc.inventario_service.exception.StockInsuficienteException;
import cl.duoc.inventario_service.mapper.InventarioMapper;
import cl.duoc.inventario_service.model.Inventario;
import cl.duoc.inventario_service.repository.InventarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InventarioService {

    @Autowired
    private InventarioRepository repository;

    @Autowired
    private InventarioMapper mapper;

    @Autowired
    private ProductoClient productoClient;

    public InventarioService(InventarioRepository repository,
                             InventarioMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }

    public List<Inventario> findAll() {
        return repository.findAll();
    }

    public Inventario findById(Long id) {
        return repository.findById(id).orElse(null);
    }

    public Inventario save(Inventario inventario) {
        ProductoDTO producto =
                productoClient.buscarProducto(inventario.getProductoId());

        if (producto == null) {
            throw new RuntimeException("Producto no existe");
        }

        return repository.save(inventario);
    }

    public Inventario update(Long id, Inventario inventario) {
        ProductoDTO producto =
                productoClient.buscarProducto(inventario.getProductoId());

        if (producto == null) {
            throw new RuntimeException("Producto no existe");
        }

        Inventario existente = findById(id);

        existente.setProductoId(inventario.getProductoId());
        existente.setCantidadDisponible(inventario.getCantidadDisponible());

        return repository.save(existente);
    }

    public void delete(Long id) {
        repository.deleteById(id);
    }

    public InventarioDTO findDTO(Long id) {
        return mapper.toDTO(findById(id));
    }

    public List<InventarioDTO> findDTOList() {
        return mapper.toDTOList(findAll());
    }

    public Inventario buscarPorProducto(Long productoId) {
        return repository.findByProductoId(productoId).orElse(null);
    }

    public List<Inventario> bajoStock(Integer umbral) {
        return repository.findByCantidadDisponibleLessThanEqual(umbral);
    }

    public void reservarStock(Long productoId, Integer cantidad) {
        Inventario inventario = repository.findByProductoId(productoId)
                .orElseThrow(() -> new RuntimeException(
                        "Inventario no encontrado para productoId: " + productoId));

        if (cantidad > inventario.getCantidadDisponible()) {
            throw new StockInsuficienteException(
                    "Stock insuficiente. Disponible: "
                            + inventario.getCantidadDisponible()
            );
        }

        inventario.setCantidadDisponible(
                inventario.getCantidadDisponible() - cantidad
        );

        repository.save(inventario);
    }
}