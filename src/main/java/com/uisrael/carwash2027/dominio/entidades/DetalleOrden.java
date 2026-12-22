package com.uisrael.carwash2027.dominio.entidades;

import java.math.BigDecimal;

public class DetalleOrden {

	private int id;
	private int ordenId;
	private int tarifaId;
	private BigDecimal subtotal;

	public DetalleOrden() {

	}

	public int getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public int getOrdenId() {
		return ordenId;
	}

	public void setOrdenId(Integer ordenId) {
		this.ordenId = ordenId;
	}

	public int getTarifaId() {
		return tarifaId;
	}

	public void setTarifaId(Integer tarifaId) {
		this.tarifaId = tarifaId;
	}

	public BigDecimal getSubtotal() {
		return subtotal;
	}

	public void setSubtotal(BigDecimal subtotal) {
		this.subtotal = subtotal;
	}

	@Override
	public String toString() {
		return "DetalleOrden [id=" + id + ", ordenId=" + ordenId + ", tarifaId=" + tarifaId + ", subtotal=" + subtotal
				+ "]";
	}

}
