package ufps.edu.ejercicio.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ufps.edu.ejercicio.models.ProductoVenta;
import ufps.edu.ejercicio.services.ProductoVentaService;
import ufps.edu.ejercicio.utils.ApiResponse;

@RestController
@RequestMapping("/productosventa")
public class ProductoVentaController {

    @Autowired
    private ProductoVentaService productoVentaService;

    @GetMapping
    public ApiResponse<List<ProductoVenta>> getAllProductoVentas() {
        return new ApiResponse<>("success", "Lista de productos en ventas obtenida correctamente", productoVentaService.getAllProductoVentas());
    }

    @GetMapping("/{id}")
    public ApiResponse<ProductoVenta> getProductoVenta(@PathVariable Integer id) {
        ProductoVenta productoVenta = productoVentaService.getProductoVenta(id);
        if (productoVenta == null)
            return new ApiResponse<>("error", "ProductoVenta no encontrado", null);
        return new ApiResponse<>("success", "ProductoVenta encontrado", productoVenta);
    }

    @PostMapping
    public ApiResponse<ProductoVenta> createProductoVenta(@RequestBody ProductoVenta productoVenta) {
        return new ApiResponse<>("success", "ProductoVenta creado correctamente", productoVentaService.saveProductoVenta(productoVenta));
    }

    @PutMapping("/{id}")
    public ApiResponse<ProductoVenta> updateProductoVenta(@PathVariable Integer id, @RequestBody ProductoVenta productoVenta) {
        ProductoVenta actualizado = productoVentaService.updateProductoVenta(id, productoVenta);
        if (actualizado == null)
            return new ApiResponse<>("error", "Error al actualizar el productoVenta", null);
        return new ApiResponse<>("success", "ProductoVenta actualizado correctamente", actualizado);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteProductoVenta(@PathVariable Integer id) {
        if (!productoVentaService.deleteProductoVenta(id))
            return new ApiResponse<>("error", "Error al eliminar el productoVenta", null);
        return new ApiResponse<>("success", "ProductoVenta eliminado correctamente", null);
    }
}
