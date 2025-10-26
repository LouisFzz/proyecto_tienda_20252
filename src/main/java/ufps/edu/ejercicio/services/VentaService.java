package ufps.edu.ejercicio.services;

import java.util.List;
import java.util.Optional;
import java.util.Date;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ufps.edu.ejercicio.models.Venta;
import ufps.edu.ejercicio.models.Cliente;
import ufps.edu.ejercicio.repositories.VentaRepository;
import ufps.edu.ejercicio.repositories.ClienteRepository;

@Service
public class VentaService {

    @Autowired
    private VentaRepository ventaRepository;

    @Autowired
    private ClienteRepository clienteRepository; // para validar cliente si viene sólo id

    public List<Venta> getAllVentas() {
        return ventaRepository.findAll();
    }

    public Venta getVenta(Integer id) {
        return ventaRepository.findById(id).orElse(null);
    }

    public Venta saveVenta(Venta venta) {
        // validar cliente si viene
        if (venta.getCliente() != null && venta.getCliente().getDocumento() != null) {
            Cliente c = clienteRepository.findById(venta.getCliente().getDocumento()).orElse(null);
            venta.setCliente(c);
        }
        if (venta.getFecha() == null) {
            venta.setFecha(new Date());
        }
        return ventaRepository.save(venta);
    }

    public Venta updateVenta(Integer id, Venta venta) {
        Optional<Venta> opt = ventaRepository.findById(id);
        if (!opt.isPresent()) return null;

        Venta existente = opt.get();
        existente.setFecha(venta.getFecha() != null ? venta.getFecha() : existente.getFecha());
        existente.setTotal(venta.getTotal());
        // cliente
        if (venta.getCliente() != null && venta.getCliente().getDocumento() != null) {
            Cliente c = clienteRepository.findById(venta.getCliente().getDocumento()).orElse(null);
            existente.setCliente(c);
        }
        // Si manejas lista de ProductoVenta, decides si la actualizas acá (cuidado con cascades)
        return ventaRepository.save(existente);
    }

    public Venta deleteVenta(Integer id) {
        Optional<Venta> opt = ventaRepository.findById(id);
        if (!opt.isPresent()) return null;
        Venta found = opt.get();
        ventaRepository.deleteById(id);
        return found;
    }
}
