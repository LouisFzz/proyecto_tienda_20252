package ufps.edu.ejercicio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ufps.edu.ejercicio.models.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {
}
