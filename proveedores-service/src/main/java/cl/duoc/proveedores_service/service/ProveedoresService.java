package cl.duoc.proveedores_service.service;

import cl.duoc.proveedores_service.dto.ProveedorDTO;
import cl.duoc.proveedores_service.exception.RecursoNoEncontradoException;
import cl.duoc.proveedores_service.mapper.ProveedoresMapper;
import cl.duoc.proveedores_service.model.Proveedor;
import cl.duoc.proveedores_service.repository.ProveedoresRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProveedoresService {

    @Autowired
    private ProveedoresRepository proveedorRepository;

    @Autowired
    private ProveedoresMapper proveedorMapper;

    public List<Proveedor> findAll() {
        return proveedorRepository.findAll();
    }

    public Proveedor findById(Long id) {
        return proveedorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Proveedor no encontrado con id: " + id));
    }

    public Proveedor save(Proveedor p) {
        return proveedorRepository.save(p);
    }

    public Proveedor update(Long id, Proveedor p) {
        Proveedor actual = proveedorRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Proveedor no encontrado con id: " + id));
        actual.setNombreEmpresa(p.getNombreEmpresa());
        actual.setContacto(p.getContacto());
        actual.setTelefono(p.getTelefono());
        actual.setDireccion(p.getDireccion());
        return proveedorRepository.save(actual);
    }

    public void delete(Long id) {
        if (!proveedorRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Proveedor no encontrado con id: " + id);
        }
        proveedorRepository.deleteById(id);
    }

    public ProveedorDTO findDTO(Long id) {
        return proveedorMapper.toDTO(findById(id));
    }

    public List<ProveedorDTO> findDTOList() {
        return proveedorMapper.toDTOList(findAll());
    }

    public List<ProveedorDTO> proveedoresPorNombre(String nombreEmpresa) {
        return proveedorMapper.toDTOList(proveedorRepository.findByNombreEmpresaContainingIgnoreCase(nombreEmpresa));
    }

    public List<ProveedorDTO> proveedoresPorContacto(String contacto) {
        return proveedorMapper.toDTOList(proveedorRepository.findByContactoContainingIgnoreCase(contacto));
    }

    public List<ProveedorDTO> proveedoresPorTelefono(String telefono) {
        return proveedorMapper.toDTOList(proveedorRepository.findByTelefonoContaining(telefono));
    }

    public List<ProveedorDTO> proveedoresPorInicial(String inicial) {
        return proveedorMapper.toDTOList(proveedorRepository.findByNombreEmpresaStartingWithIgnoreCase(inicial));
    }

    public List<ProveedorDTO> proveedoresCombinado(String nombreEmpresa, String direccion) {
        return proveedorMapper.toDTOList(
                proveedorRepository.findByNombreEmpresaContainingIgnoreCaseOrDireccionContainingIgnoreCase(nombreEmpresa, direccion)
        );
    }
}