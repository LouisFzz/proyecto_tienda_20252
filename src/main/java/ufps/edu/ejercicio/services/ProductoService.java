package ufps.edu.ejercicio.services;

import ufps.edu.ejercicio.models.Cliente;
import ufps.edu.ejercicio.models.Producto;
import ufps.edu.ejercicio.repositories.ClienteRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class ProductoService {

    @Autowired
    private ClienteRepository clienteRepository;

    public List<Cliente> getAllClientes() {
        return clienteRepository.findAll();
    }

    public Optional<Cliente> getClienteById(String documento) {
        return clienteRepository.findById(documento);
    }

    public Cliente createCliente(Cliente cliente) {
        return clienteRepository.save(cliente);
    }

    public Cliente updateCliente(String documento, Cliente clienteDetails) {
        return clienteRepository.findById(documento)
                .map(cliente -> {
                    cliente.setNombre(clienteDetails.getNombre());
                    cliente.setFechaNacimiento(clienteDetails.getFechaNacimiento());
                    cliente.setEmail(clienteDetails.getEmail());
                    return clienteRepository.save(cliente);
                })
                .orElseThrow(() -> new RuntimeException("Cliente not found with documento: " + documento));
    }

    public void deleteCliente(String documento) {
        if (!clienteRepository.existsById(documento)) {
            throw new RuntimeException("Cliente not found with documento: " + documento);
        }
        clienteRepository.deleteById(documento);
    }

	public void delete(Integer id) {
		// TODO Auto-generated method stub
		
	}

	public Object create(Producto in, Integer categoriaId) {
		// TODO Auto-generated method stub
		return null;
	}

	public Object findById(Integer id) {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Producto> findAll() {
		// TODO Auto-generated method stub
		return null;
	}

	public List<Producto> searchByNombre(String search) {
		// TODO Auto-generated method stub
		return null;
	}

	
}