package ufps.edu.ejercicio.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import ufps.edu.ejercicio.models.Cliente;

public interface ClienteRepository extends JpaRepository<Cliente, Integer> {
}
