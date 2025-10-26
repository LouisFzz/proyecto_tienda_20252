package ufps.edu.ejercicio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ufps.edu.ejercicio.models.Venta;

public interface VentaRepository extends JpaRepository<Venta, Integer> {
}
