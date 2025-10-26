package ufps.edu.ejercicio.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ufps.edu.ejercicio.models.Producto;
import ufps.edu.ejercicio.services.ProductoService;
import ufps.edu.ejercicio.utils.ApiResponse;

@RestController
@RequestMapping("/productos")
public class ProductoController {

    @Autowired
    private ProductoService productoService;

    @GetMapping
    public ApiResponse<List<Producto>> getAllProductos() {
        return new ApiResponse<>("success", "Lista de productos obtenida correctamente", productoService.getAllProductos());
    }

    @GetMapping("/{id}")
    public ApiResponse<Producto> getProducto(@PathVariable Integer id) {
        Producto producto = productoService.getProducto(id);
        if (producto == null)
            return new ApiResponse<>("error", "Producto no encontrado", null);
        return new ApiResponse<>("success", "Producto encontrado", producto);
    }

    @PostMapping
    public ApiResponse<Producto> createProducto(@RequestBody Producto producto) {
        return new ApiResponse<>("success", "Producto creado correctamente", productoService.saveProducto(producto));
    }

    @PutMapping("/{id}")
    public ApiResponse<Producto> updateProducto(@PathVariable Integer id, @RequestBody Producto producto) {
        Producto actualizado = productoService.updateProducto(id, producto);
        if (actualizado == null)
            return new ApiResponse<>("error", "Error al actualizar el producto", null);
        return new ApiResponse<>("success", "Producto actualizado correctamente", actualizado);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteProducto(@PathVariable Integer id) {
        if (!productoService.deleteProducto(id))
            return new ApiResponse<>("error", "Error al eliminar el producto", null);
        return new ApiResponse<>("success", "Producto eliminado correctamente", null);
    }
}
