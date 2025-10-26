package ufps.edu.ejercicio.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ufps.edu.ejercicio.models.ProductoVenta;
import ufps.edu.ejercicio.models.Producto;
import ufps.edu.ejercicio.models.Venta;
import ufps.edu.ejercicio.repositories.ProductoVentaRepository;
import ufps.edu.ejercicio.repositories.ProductoRepository;
import ufps.edu.ejercicio.repositories.VentaRepository;

@Service
public class ProductoVentaService {

    @Autowired
    private ProductoVentaRepository productoVentaRepository;

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private VentaRepository ventaRepository;

    public List<ProductoVenta> getAllProductoVentas() {
        return productoVentaRepository.findAll();
    }

    public ProductoVenta getProductoVenta(Integer id) {
        return productoVentaRepository.findById(id).orElse(null);
    }

    public ProductoVenta saveProductoVenta(ProductoVenta pv) {
        // validar producto y venta si vienen como ids
        if (pv.getProducto() != null && pv.getProducto().getId() != null) {
            Producto p = productoRepository.findById(pv.getProducto().getId()).orElse(null);
            pv.setProducto(p);
        }
        if (pv.getVenta() != null && pv.getVenta().getId() != null) {
            Venta v = ventaRepository.findById(pv.getVenta().getId()).orElse(null);
            pv.setVenta(v);
        }
        return productoVentaRepository.save(pv);
    }

    public ProductoVenta updateProductoVenta(Integer id, ProductoVenta pv) {
        Optional<ProductoVenta> opt = productoVentaRepository.findById(id);
        if (!opt.isPresent()) return null;

        ProductoVenta existente = opt.get();
        existente.setCantidad(pv.getCantidad());
        existente.setPrecio(pv.getPrecio());
        existente.setSubtotal(pv.getSubtotal()); // si tienes subtotal
        // actualizar relaciones si vienen
        if (pv.getProducto() != null && pv.getProducto().getId() != null) {
            Producto p = productoRepository.findById(pv.getProducto().getId()).orElse(null);
            existente.setProducto(p);
        }
        if (pv.getVenta() != null && pv.getVenta().getId() != null) {
            Venta v = ventaRepository.findById(pv.getVenta().getId()).orElse(null);
            existente.setVenta(v);
        }
        return productoVentaRepository.save(existente);
    }

    public ProductoVenta deleteProductoVenta(Integer id) {
        Optional<ProductoVenta> opt = productoVentaRepository.findById(id);
        if (!opt.isPresent()) return null;
        ProductoVenta found = opt.get();
        productoVentaRepository.deleteById(id);
        return found;
    }
}
