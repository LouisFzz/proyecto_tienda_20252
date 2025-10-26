package ufps.edu.ejercicio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ufps.edu.ejercicio.models.Categoria;

public interface CategoriaRepository extends JpaRepository<Categoria, Integer> {
}
