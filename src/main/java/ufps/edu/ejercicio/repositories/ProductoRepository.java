package ufps.edu.ejercicio.repositories;

import ufps.edu.ejercicio.models.Producto;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductoRepository extends JpaRepository<Producto, Integer>{

}
