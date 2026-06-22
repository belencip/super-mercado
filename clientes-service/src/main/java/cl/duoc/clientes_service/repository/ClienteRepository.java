package cl.duoc.clientes_service.repository;

import cl.duoc.clientes_service.model.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<Cliente, Long> {

Optional<Cliente> findByEmail(String email);

List<Cliente> findByNombreContainingIgnoreCase(String nombre);

List<Cliente> findByApellidoContainingIgnoreCase(String apellido);

List<Cliente> findByDireccionIsNull();

List<Cliente> findByTelefonoContaining(String telefono);
}