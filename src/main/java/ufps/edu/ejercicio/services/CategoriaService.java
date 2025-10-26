package co.edu.ufps.demo.services;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import co.edu.ufps.demo.models.Categoria;
import co.edu.ufps.demo.repositories.CategoriaRepository;

@Service
public class CategoriaService {

    @Autowired
    private CategoriaRepository categoriaRepository;

    public List<Categoria> getAllCategorias() {
        return categoriaRepository.findAll();
    }

    public Categoria getCategoria(Integer id) {
        return categoriaRepository.findById(id).orElse(null);
    }

    public Categoria saveCategoria(Categoria categoria) {
        return categoriaRepository.save(categoria);
    }

    public Categoria updateCategoria(Integer id, Categoria categoria) {
        Optional<Categoria> opt = categoriaRepository.findById(id);
        if (!opt.isPresent()) return null;

        Categoria existente = opt.get();
        existente.setDescripcion(categoria.getDescripcion()); // o setNombre según tu modelo
        return categoriaRepository.save(existente);
    }

    public Categoria deleteCategoria(Integer id) {
        Optional<Categoria> opt = categoriaRepository.findById(id);
        if (!opt.isPresent()) return null;
        Categoria found = opt.get();
        categoriaRepository.deleteById(id);
        return found;
    }
}
