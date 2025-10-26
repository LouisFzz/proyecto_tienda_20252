package ufps.edu.ejercicio.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ufps.edu.ejercicio.models.Cliente;
import ufps.edu.ejercicio.services.ClienteService;
import ufps.edu.ejercicio.utils.ApiResponse;

@RestController
@RequestMapping("/clientes")
public class ClienteController {

    @Autowired
    private ClienteService clienteService;

    @GetMapping
    public ApiResponse<List<Cliente>> getAllClientes() {
        return new ApiResponse<>("success", "Lista de clientes obtenida correctamente", clienteService.getAllClientes());
    }

    @GetMapping("/{id}")
    public ApiResponse<Cliente> getCliente(@PathVariable Integer id) {
        Cliente cliente = clienteService.getCliente(id);
        if (cliente == null)
            return new ApiResponse<>("error", "Cliente no encontrado", null);
        return new ApiResponse<>("success", "Cliente encontrado", cliente);
    }

    @PostMapping
    public ApiResponse<Cliente> createCliente(@RequestBody Cliente cliente) {
        return new ApiResponse<>("success", "Cliente creado correctamente", clienteService.saveCliente(cliente));
    }

    @PutMapping("/{id}")
    public ApiResponse<Cliente> updateCliente(@PathVariable Integer id, @RequestBody Cliente cliente) {
        Cliente actualizado = clienteService.updateCliente(id, cliente);
        if (actualizado == null)
            return new ApiResponse<>("error", "Error al actualizar el cliente", null);
        return new ApiResponse<>("success", "Cliente actualizado correctamente", actualizado);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCliente(@PathVariable Integer id) {
        if (!clienteService.deleteCliente(id))
            return new ApiResponse<>("error", "Error al eliminar el cliente", null);
        return new ApiResponse<>("success", "Cliente eliminado correctamente", null);
    }
}
