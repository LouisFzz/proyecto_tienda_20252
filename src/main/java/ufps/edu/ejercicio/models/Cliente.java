package ufps.edu.ejercicio.models;

import java.util.Date;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Cliente {
	
	@Id
	private Integer documento;
	
	private String nombre;
	
	@Column(name="fecha_nacimiento")
	private Date fechaNacimiento;
	
	private String email;
	
}
