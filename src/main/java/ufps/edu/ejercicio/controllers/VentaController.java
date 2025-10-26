package ufps.edu.ejercicio.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ufps.edu.ejercicio.models.Venta;
import ufps.edu.ejercicio.services.VentaService;
import ufps.edu.ejercicio.utils.ApiResponse;

@RestController
@RequestMapping("/ventas")
public class VentaController {

    @Autowired
    private VentaService ventaService;

    @GetMapping
    public ApiResponse<List<Venta>> getAllVentas() {
        return new ApiResponse<>("success", "Lista de ventas obtenida correctamente", ventaService.getAllVentas());
    }

    @GetMapping("/{id}")
    public ApiResponse<Venta> getVenta(@PathVariable Integer id) {
        Venta venta = ventaService.getVenta(id);
        if (venta == null)
            return new ApiResponse<>("error", "Venta no encontrada", null);
        return new ApiResponse<>("success", "Venta encontrada", venta);
    }

    @PostMapping
    public ApiResponse<Venta> createVenta(@RequestBody Venta venta) {
        return new ApiResponse<>("success", "Venta creada correctamente", ventaService.saveVenta(venta));
    }

    @PutMapping("/{id}")
    public ApiResponse<Venta> updateVenta(@PathVariable Integer id, @RequestBody Venta venta) {
        Venta actualizado = ventaService.updateVenta(id, venta);
        if (actualizado == null)
            return new ApiResponse<>("error", "Error al actualizar la venta", null);
        return new ApiResponse<>("success", "Venta actualizada correctamente", actualizado);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteVenta(@PathVariable Integer id) {
        if (!ventaService.deleteVenta(id))
            return new ApiResponse<>("error", "Error al eliminar la venta", null);
        return new ApiResponse<>("success", "Venta eliminada correctamente", null);
    }
}
