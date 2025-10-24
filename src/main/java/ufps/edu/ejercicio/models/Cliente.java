package ufps.edu.ejercicio.models;

import java.util.Date;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Cliente {
	
	@Id
	public Integer documento;
	
	public String nombre;
	
	public Date fecha_nacimiento;
	
	public String email;
	
}
