package cl.duoc.proveedores_service.mapper;

import cl.duoc.proveedores_service.dto.ProveedorDTO;
import cl.duoc.proveedores_service.model.Proveedor;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class ProveedoresMapper {

    public ProveedorDTO toDTO(Proveedor p) {
        if (p == null) return null;
        ProveedorDTO dto = new ProveedorDTO();
        dto.setIdProveedor(p.getIdProveedor());
        dto.setNombreEmpresa(p.getNombreEmpresa());
        dto.setContacto(p.getContacto());
        dto.setTelefono(p.getTelefono());
        dto.setDireccion(p.getDireccion());
        return dto;
    }

    public List<ProveedorDTO> toDTOList(List<Proveedor> listado) {
        return listado.stream().map(this::toDTO).toList();
    }
}