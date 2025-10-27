package ufps.edu.ejercicio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ufps.edu.ejercicio.models.ProductoVenta;
import ufps.edu.ejercicio.models.ProductoVentaId;

public interface ProductoVentaRepository extends JpaRepository<ProductoVenta, ProductoVentaId> {
}
