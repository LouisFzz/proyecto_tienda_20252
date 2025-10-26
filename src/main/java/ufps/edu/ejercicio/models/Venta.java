package ufps.edu.ejercicio.models;

import java.util.Date;

import java.util.List;

import jakarta.persistence.*;
import lombok.Data;

@Data
@Entity
public class Venta {
	
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	@Column(name="fecha")
	private Date fecha;
	
	private Double total;
	
	@ManyToOne
	@JoinColumn(name = "cliente_id")
	private Cliente cliente;
	
	@OneToMany(mappedBy = "venta", cascade = CascadeType.ALL)
	private List<ProductoVenta> productos;
	 
}
