package com.tienda.api.service;

import com.tienda.api.exception.ResourceNotFoundException;
import com.tienda.api.model.Cliente;
import com.tienda.api.repository.ClienteRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public ClienteService(ClienteRepository clienteRepository) {
        this.clienteRepository = clienteRepository;
    }

    public List<Cliente> findAll() {
        return clienteRepository.findAll();
    }

    public Cliente findById(Integer id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Cliente no encontrado con id: " + id));
    }

    public Cliente save(Cliente cliente) {
        Optional<Cliente> clienteExistente = clienteRepository.findByDui(cliente.getDui());

        if (clienteExistente.isPresent()) {
            throw new IllegalStateException("Ya existe un cliente registrado con el DUI: " + cliente.getDui());
        }
        return clienteRepository.save(cliente);
    }

    public void deleteById(Integer id) {
        if (!clienteRepository.existsById(id)) {
            throw new ResourceNotFoundException("No se puede eliminar. Cliente no encontrado con id: " + id);
        }
        clienteRepository.deleteById(id);
    }
}