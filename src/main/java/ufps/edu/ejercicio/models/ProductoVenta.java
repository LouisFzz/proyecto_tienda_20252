package ufps.edu.ejercicio.models;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "producto_venta")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProductoVenta {
	
	@EmbeddedId
    private ProductoVentaId id;

    @ManyToOne
    @MapsId("ventaId")
    @JoinColumn(name = "venta_id")
    private Venta venta;

    @ManyToOne
    @MapsId("productoId")
    @JoinColumn(name = "producto_id")
    private Producto producto;

    private Integer cantidad;

    @Column(precision = 10, scale = 0)
    private Double precio;

	public Integer getCantidad() {
		return cantidad;
	}

	public void setCantidad(Integer cantidad) {
		this.cantidad = cantidad;
	}

}
