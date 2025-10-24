package ufps.edu.ejercicio.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class ProductoVenta {
	
	@Id
	public Integer venta_id;
	
	@Id
	public Integer producto_id;
	
	public int cantidad;
	
	public float precio;

}
