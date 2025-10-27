package ufps.edu.ejercicio.dto;

import java.util.List;

import lombok.Data;

@Data
public class VentaRequestDTO {

	private String documento;
	public String getDocumento() {
		return documento;
	}
	public void setDocumento(String documento) {
		this.documento = documento;
	}
	public List<VentaDetalleDTO> getDetalle() {
		return detalle;
	}
	public void setDetalle(List<VentaDetalleDTO> detalle) {
		this.detalle = detalle;
	}
	private List<VentaDetalleDTO> detalle;
}
