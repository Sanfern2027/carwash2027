package com.uisrael.carwash2027.dominio.entidades;

import java.math.BigDecimal;

public class Tarifa {

	private int id;
	private int tipoVehiculoId;
	private int servicioId;
	private BigDecimal precio;

	public Tarifa() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getTipoVehiculoId() {
		return tipoVehiculoId;
	}

	public void setTipoVehiculoId(int tipoVehiculoId) {
		this.tipoVehiculoId = tipoVehiculoId;
	}

	public int getServicioId() {
		return servicioId;
	}

	public void setServicioId(int servicioId) {
		this.servicioId = servicioId;
	}

	public BigDecimal getPrecio() {
		return precio;
	}

	public void setPrecio(BigDecimal precio) {
		this.precio = precio;
	}

	@Override
	public String toString() {
		return "Tarifa [id=" + id + ", tipoVehiculoId=" + tipoVehiculoId + ", servicioId=" + servicioId + ", precio="
				+ precio + "]";
	}

}