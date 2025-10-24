package ufps.edu.ejercicio.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Categoria {
	
	@Id
	public Integer id;
	
	public String descripcion;

}
