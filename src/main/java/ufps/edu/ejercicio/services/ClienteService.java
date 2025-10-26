package co.edu.ufps.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.ufps.demo.models.Cliente;
import co.edu.ufps.demo.repositories.ClienteRepository;

@Service
public class ClienteService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    public Cliente getCliente(Integer id) {
        return clienteRepository.findById(id).orElse(null);
    }

    public Cliente saveCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente updateCliente(Integer id, Cliente cliente) {
        Optional<Cliente> opt = clienteRepository.findById(id);
        if (!opt.isPresent()) return null;

        Cliente existente = opt.get();
        // Copiar campos (no tocamos el id)
        existente.setNombre(cliente.getNombre());
        existente.setEmail(cliente.getEmail());
        existente.setTelefono(cliente.getTelefono());
        existente.setFecha_nacimiento(cliente.getFecha_nacimiento()); // si existe en tu modelo
        return clienteRepository.save(existente);
    }

    public Cliente deleteCliente(Integer id) {
        Optional<Cliente> opt = clienteRepository.findById(id);
        if (!opt.isPresent()) return null;
        Cliente found = opt.get();
        clienteRepository.deleteById(id);
        return found;
    }
}
