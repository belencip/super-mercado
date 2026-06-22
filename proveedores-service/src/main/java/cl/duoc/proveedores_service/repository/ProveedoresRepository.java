package cl.duoc.proveedores_service.repository;

import cl.duoc.proveedores_service.model.Proveedor;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProveedoresRepository extends JpaRepository<Proveedor, Long> {

List<Proveedor> findByNombreEmpresaContainingIgnoreCase(String nombreEmpresa);

List<Proveedor> findByContactoContainingIgnoreCase(String contacto);

List<Proveedor> findByTelefonoContaining(String telefono);

List<Proveedor> findByNombreEmpresaStartingWithIgnoreCase(String inicial);

List<Proveedor> findByNombreEmpresaContainingIgnoreCaseOrDireccionContainingIgnoreCase(String nombreEmpresa, String direccion);
}