package ufps.edu.ejercicio.repositories;

import ufps.edu.ejercicio.models.Cliente;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ClienteRepository extends JpaRepository<Cliente, Integer>{

}