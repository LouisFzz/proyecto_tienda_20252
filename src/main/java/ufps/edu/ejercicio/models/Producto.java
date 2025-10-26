package ufps.edu.ejercicio.models;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Producto {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String nombre;
	
	private String descripcion;
	
	private Integer cantidad;
	
	private Double precio;
	
	@ManyToOne
    @JoinColumn(name = "tipo_id")
	private Categoria categoria;

}
