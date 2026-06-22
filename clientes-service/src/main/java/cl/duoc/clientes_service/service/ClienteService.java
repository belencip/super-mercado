package cl.duoc.clientes_service.service;

import cl.duoc.clientes_service.dto.ClienteDTO;
import cl.duoc.clientes_service.exception.RecursoNoEncontradoException;
import cl.duoc.clientes_service.mapper.ClienteMapper;
import cl.duoc.clientes_service.model.Cliente;
import cl.duoc.clientes_service.repository.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    @Autowired
    private ClienteMapper clienteMapper;

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Cliente findById(Long id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con id: " + id));
    }

    public Cliente save(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente update(Long id, Cliente cliente) {
        Cliente actual = clienteRepository.findById(id)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con id: " + id));
        actual.setNombre(cliente.getNombre());
        actual.setApellido(cliente.getApellido());
        actual.setEmail(cliente.getEmail());
        actual.setTelefono(cliente.getTelefono());
        actual.setDireccion(cliente.getDireccion());
        return clienteRepository.save(actual);
    }

    public void delete(Long id) {
        if (!clienteRepository.existsById(id)) {
            throw new RecursoNoEncontradoException("Cliente no encontrado con id: " + id);
        }
        clienteRepository.deleteById(id);
    }

    public ClienteDTO findDTO(Long id) {
        return clienteMapper.toDTO(findById(id));
    }

    public List<ClienteDTO> findDTOList() {
        return clienteMapper.toDTOList(findAll());
    }

    public List<ClienteDTO> clientesPorNombre(String nombre) {
        return clienteMapper.toDTOList(clienteRepository.findByNombreContainingIgnoreCase(nombre));
    }

    public List<ClienteDTO> clientesPorApellido(String apellido) {
        return clienteMapper.toDTOList(clienteRepository.findByApellidoContainingIgnoreCase(apellido));
    }

    public ClienteDTO clientePorEmail(String email) {
        return clienteMapper.toDTO(clienteRepository.findByEmail(email)
                .orElseThrow(() -> new RecursoNoEncontradoException("Cliente no encontrado con email: " + email)));
    }

    public List<ClienteDTO> clientesPorTelefono(String telefono) {
        return clienteMapper.toDTOList(clienteRepository.findByTelefonoContaining(telefono));
    }

    public List<ClienteDTO> clientesSinDireccion() {
        return clienteMapper.toDTOList(clienteRepository.findByDireccionIsNull());
    }
}