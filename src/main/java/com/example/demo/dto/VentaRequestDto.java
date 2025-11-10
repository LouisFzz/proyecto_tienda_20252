package com.example.demo.dto;

import java.util.List;

import lombok.Data;

@Data
public class VentaRequestDto {
	
	private String documento;
	private List<VentaDetalleRequestDto> detalle;
	public String getDocumento() {
		return documento;
	}
	public void setDocumento(String documento) {
		this.documento = documento;
	}
	public List<VentaDetalleRequestDto> getDetalle() {
		return detalle;
	}
	public void setDetalle(List<VentaDetalleRequestDto> detalle) {
		this.detalle = detalle;
	}


}
