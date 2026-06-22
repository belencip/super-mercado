package cl.duoc.productos_service.service;

import cl.duoc.productos_service.dto.ProductoDTO;
import cl.duoc.productos_service.exception.RecursoNoEncontradoException;
import cl.duoc.productos_service.mapper.ProductoMapper;
import cl.duoc.productos_service.model.Producto;
import cl.duoc.productos_service.repository.ProductoRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import cl.duoc.productos_service.client.ProveedorClient;
import cl.duoc.productos_service.dto.ProveedorDTO;

import java.util.List;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private ProductoMapper productoMapper;

    @Autowired
    private ProveedorClient proveedorClient;

    public List<Producto> findAll() {
        return productoRepository.findAll();
    }

    public Producto findById(Long id) {
        return productoRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Producto no encontrado con id: " + id));
    }

    public Producto save(Producto p) {
        ProveedorDTO proveedor = proveedorClient.buscarProveedor(p.getIdProveedor());

        p.setNombre_proveedor(proveedor.getNombreEmpresa());

        return productoRepository.save(p);
    }

    public Producto update(Long id, Producto p) {
        Producto actual = productoRepository.findById(id)
                .orElseThrow(() ->
                        new RecursoNoEncontradoException(
                                "Producto no encontrado con id: " + id));

        ProveedorDTO proveedor = proveedorClient.buscarProveedor(p.getIdProveedor());

        actual.setNombre(p.getNombre());
        actual.setDescripcion(p.getDescripcion());
        actual.setPrecio(p.getPrecio());
        actual.setCategoria(p.getCategoria());

        actual.setIdProveedor(p.getIdProveedor());
        actual.setNombre_proveedor(proveedor.getNombreEmpresa());

        return productoRepository.save(actual);
    }

    public void delete(Long id) {
        if (!productoRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Producto no encontrado con id: " + id);
        }
        productoRepository.deleteById(id);
    }

    public ProductoDTO findDTO(Long id) {

        Producto producto = findById(id);

        ProductoDTO dto = productoMapper.toDTO(producto);

        ProveedorDTO proveedor =
                proveedorClient.buscarProveedor(producto.getIdProveedor());

        dto.setIdProveedor(proveedor.getIdProveedor());
        dto.setNombreProveedor(proveedor.getNombreEmpresa());

        return dto;
    }

    public List<ProductoDTO> findDTOList() {

        List<Producto> productos = findAll();

        return productos.stream().map(producto -> {

            ProductoDTO dto = productoMapper.toDTO(producto);

            ProveedorDTO proveedor =
                    proveedorClient.buscarProveedor(producto.getIdProveedor());

            dto.setIdProveedor(proveedor.getIdProveedor());
            dto.setNombreProveedor(proveedor.getNombreEmpresa());

            return dto;

        }).toList();
    }

    public List<ProductoDTO> productosPorNombre(String nombre) {
        return productoMapper.toDTOList(productoRepository.findByNombreContainingIgnoreCase(nombre));
    }

    public List<ProductoDTO> productosPorCategoria(String categoria) {
        return productoMapper.toDTOList(productoRepository.findByCategoriaIgnoreCase(categoria));
    }

    public List<ProductoDTO> productosPorRangoPrecio(Integer min, Integer max) {
        return productoMapper.toDTOList(productoRepository.findByPrecioBetween(min, max));
    }

    public List<ProductoDTO> productosPorProveedor(Long idProveedor) {
        return productoMapper.toDTOList(productoRepository.findByIdProveedor(idProveedor));
    }

    public List<ProductoDTO> productosPorCategoriaYPrecio(String categoria, Integer min) {
        return productoMapper.toDTOList(productoRepository.findByCategoriaIgnoreCaseAndPrecioGreaterThanEqual(categoria, min));
    }
}