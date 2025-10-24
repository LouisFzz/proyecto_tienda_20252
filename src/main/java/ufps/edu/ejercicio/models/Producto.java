package ufps.edu.ejercicio.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Producto {
	
	@Id
	public Integer id;
	
	public String nombre;
	
	public String descripcion;
	
	public Integer cantidad;
	
	public float precio;
	
	public Integer tipoId;

}
