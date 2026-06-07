package scc.banco.services;

import scc.banco.exceptions.ResourceNotFoundException;
import scc.banco.exceptions.BusinessException;
import scc.banco.models.ClienteModel;
import scc.banco.repositories.IClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final IClienteRepository clienteRepository;

    public ClienteService(IClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<ClienteModel> obtenerClientes() {
        return clienteRepository.findAll();
    }

    public ClienteModel obtenerClientePorId(Integer id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con ID: " + id));
    }

    public ClienteModel agregarCliente(ClienteModel cliente) {
        validarDuplicados(cliente);
        return clienteRepository.save(cliente);
    }

    public ClienteModel actualizarCliente(Integer id, ClienteModel nuevoCliente) {
        ClienteModel clienteExistente = obtenerClientePorId(id);

        if (!clienteExistente.getDni().equals(nuevoCliente.getDni()) ||
            !clienteExistente.getEmail().equals(nuevoCliente.getEmail())) {
            validarDuplicados(nuevoCliente);
        }

        clienteExistente.setNombre(nuevoCliente.getNombre());
        clienteExistente.setEmail(nuevoCliente.getEmail());
        clienteExistente.setDni(nuevoCliente.getDni());

        return clienteRepository.save(clienteExistente);
    }

    public void eliminarCliente(Integer id) {
        obtenerClientePorId(id); // para lanzar excepción si no existe
        clienteRepository.deleteById(id);
    }

    private void validarDuplicados(ClienteModel cliente) {
        Optional<ClienteModel> clientePorDni = clienteRepository.findByDni(cliente.getDni());
        if (clientePorDni.isPresent() && !clientePorDni.get().getId().equals(cliente.getId())) {
            throw new BusinessException("Ya existe un cliente con el DNI: " + cliente.getDni());
        }

        Optional<ClienteModel> clientePorEmail = clienteRepository.findByEmail(cliente.getEmail());
        if (clientePorEmail.isPresent() && !clientePorEmail.get().getId().equals(cliente.getId())) {
            throw new BusinessException("Ya existe un cliente con el email: " + cliente.getEmail());
        }
    }
}
