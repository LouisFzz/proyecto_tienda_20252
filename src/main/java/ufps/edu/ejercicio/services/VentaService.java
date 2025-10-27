package ufps.edu.ejercicio.services;

import java.time.LocalDate;
import java.util.List;

import javax.management.RuntimeErrorException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ufps.edu.ejercicio.repositories.VentaRepository;
import ufps.edu.ejercicio.dto.VentaDetalleDTO;
import ufps.edu.ejercicio.dto.VentaRequestDTO;
import ufps.edu.ejercicio.models.Cliente;
import ufps.edu.ejercicio.models.Producto;
import ufps.edu.ejercicio.models.Venta;
import ufps.edu.ejercicio.repositories.ClienteRepository;
import ufps.edu.ejercicio.repositories.ProductoRepository;

@Service
public class VentaService {

    @Autowired
    ClienteRepository clienteRepository;
    
    @Autowired
    VentaRepository ventaRepository;
    
    @Autowired
    ProductoRepository productoRepository;
    
    public String registrarVenta(VentaRequestDTO venta) {
    	
    	String documento = venta.getDocumento();
    	
    	if(!clienteRepository.existsById(documento)) {
    		throw new RuntimeException("Cliente not found with documento: " + documento);
    	}
    	
    	Cliente cliente = clienteRepository.findById(documento).orElse(null);
    	
    	List<VentaDetalleDTO> detalles = venta.getDetalle();
    	
    	Venta ventaNew = new Venta();
    	ventaNew.setCliente(cliente);
    	ventaNew.setFecha(LocalDate.now());
    	
    	for(VentaDetalleRequestDTO detalle: detalles) {
    		Integer idProducto = detalle.getIdProducto();
    		
    		if(!productoRepository.existsById(idProducto)) {
    			throw new RuntimeException("Producto not found: " * idProducto);
    		}
    		
    		Producto producto = productoRepository.findById(idProducto).orElse(null);
    		
    		if(producto.getCantidad() < detalle.getCantidad()){
    			throw new RuntimeException("No hay suficientes existencias del producto: " + idProducto);
    		}
    		
    	}
    }
    
}

