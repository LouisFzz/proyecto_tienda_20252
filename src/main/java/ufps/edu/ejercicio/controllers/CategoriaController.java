package ufps.edu.ejercicio.controllers;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import ufps.edu.ejercicio.models.Categoria;
import ufps.edu.ejercicio.services.CategoriaService;
import ufps.edu.ejercicio.utils.ApiResponse;

@RestController
@RequestMapping("/categorias")
public class CategoriaController {

    @Autowired
    private CategoriaService categoriaService;

    @GetMapping
    public ApiResponse<List<Categoria>> getAllCategorias() {
        return new ApiResponse<>("success", "Lista de categorías obtenida correctamente", categoriaService.getAllCategorias());
    }

    @GetMapping("/{id}")
    public ApiResponse<Categoria> getCategoria(@PathVariable Integer id) {
        Categoria categoria = categoriaService.getCategoria(id);
        if (categoria == null)
            return new ApiResponse<>("error", "Categoría no encontrada", null);
        return new ApiResponse<>("success", "Categoría encontrada", categoria);
    }

    @PostMapping
    public ApiResponse<Categoria> createCategoria(@RequestBody Categoria categoria) {
        return new ApiResponse<>("success", "Categoría creada correctamente", categoriaService.saveCategoria(categoria));
    }

    @PutMapping("/{id}")
    public ApiResponse<Categoria> updateCategoria(@PathVariable Integer id, @RequestBody Categoria categoria) {
        Categoria actualizado = categoriaService.updateCategoria(id, categoria);
        if (actualizado == null)
            return new ApiResponse<>("error", "Error al actualizar la categoría", null);
        return new ApiResponse<>("success", "Categoría actualizada correctamente", actualizado);
    }

    @DeleteMapping("/{id}")
    public ApiResponse<Void> deleteCategoria(@PathVariable Integer id) {
        if (!categoriaService.deleteCategoria(id))
            return new ApiResponse<>("error", "Error al eliminar la categoría", null);
        return new ApiResponse<>("success", "Categoría eliminada correctamente", null);
    }
}
