package ufps.edu.ejercicio.models;

import java.util.Date;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Venta {
	
	@Id
	public Integer id;
	
	public Date fecha;
	
	public Integer cliente_id;
	
	public Integer total;
	

}
