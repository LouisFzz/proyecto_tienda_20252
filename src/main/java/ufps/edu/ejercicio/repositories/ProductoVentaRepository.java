package ufps.edu.ejercicio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ufps.edu.ejercicio.models.ProductoVenta;

public interface ProductoVentaRepository extends JpaRepository<ProductoVenta, Integer> {
}
