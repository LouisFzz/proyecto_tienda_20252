package ufps.edu.ejercicio.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import ufps.edu.ejercicio.models.Producto;

public interface ProductoRepository extends JpaRepository<Producto, Integer> {

	public List<Producto> findByNombreContainingIgnoreCase(String q);
}
