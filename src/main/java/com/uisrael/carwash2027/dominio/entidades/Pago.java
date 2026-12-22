package com.uisrael.carwash2027.dominio.entidades;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Pago {

	private int id;
	private int ordenId;
	private int metodoPagoId;
	private LocalDateTime fechaPago;
	private BigDecimal montoTotal;

	public Pago() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public int getOrdenId() {
		return ordenId;
	}

	public void setOrdenId(int ordenId) {
		this.ordenId = ordenId;
	}

	public int getMetodoPagoId() {
		return metodoPagoId;
	}

	public void setMetodoPagoId(int metodoPagoId) {
		this.metodoPagoId = metodoPagoId;
	}

	public LocalDateTime getFechaPago() {
		return fechaPago;
	}

	public void setFechaPago(LocalDateTime fechaPago) {
		this.fechaPago = fechaPago;
	}

	public BigDecimal getMontoTotal() {
		return montoTotal;
	}

	public void setMontoTotal(BigDecimal montoTotal) {
		this.montoTotal = montoTotal;
	}

	@Override
	public String toString() {
		return "Pago [id=" + id + ", ordenId=" + ordenId + ", metodoPagoId=" + metodoPagoId + ", fechaPago=" + fechaPago
				+ ", montoTotal=" + montoTotal + "]";
	}

}