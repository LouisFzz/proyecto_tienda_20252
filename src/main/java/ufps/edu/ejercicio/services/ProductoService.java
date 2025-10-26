package co.edu.ufps.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.ufps.demo.models.Producto;
import co.edu.ufps.demo.models.Categoria;
import co.edu.ufps.demo.repositories.ProductoRepository;
import co.edu.ufps.demo.repositories.CategoriaRepository;

@Service
public class ProductoService {

    @Autowired
    private ProductoRepository productoRepository;

    @Autowired
    private CategoriaRepository categoriaRepository; // si necesitas validar categoria al guardar/actualizar

    public List<Producto> getAllProductos() {
        return productoRepository.findAll();
    }

    public Producto getProducto(Integer id) {
        return productoRepository.findById(id).orElse(null);
    }

    public Producto saveProducto(Producto producto) {
        // opcional: validar categoria si viene sólo id
        if (producto.getCategoria() != null && producto.getCategoria().getId() != null) {
            Categoria cat = categoriaRepository.findById(producto.getCategoria().getId()).orElse(null);
            producto.setCategoria(cat);
        }
        return productoRepository.save(producto);
    }

    public Producto updateProducto(Integer id, Producto producto) {
        Optional<Producto> opt = productoRepository.findById(id);
        if (!opt.isPresent()) return null;

        Producto existente = opt.get();
        existente.setNombre(producto.getNombre());
        existente.setDescripcion(producto.getDescripcion());
        existente.setPrecio(producto.getPrecio());
        existente.setCantidad(producto.getCantidad());
        // actualizar categoria si viene
        if (producto.getCategoria() != null && producto.getCategoria().getId() != null) {
            Categoria cat = categoriaRepository.findById(producto.getCategoria().getId()).orElse(null);
            existente.setCategoria(cat);
        }
        return productoRepository.save(existente);
    }

    public Producto deleteProducto(Integer id) {
        Optional<Producto> opt = productoRepository.findById(id);
        if (!opt.isPresent()) return null;
        Producto found = opt.get();
        productoRepository.deleteById(id);
        return found;
    }
}
