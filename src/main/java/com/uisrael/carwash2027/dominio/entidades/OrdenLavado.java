package com.uisrael.carwash2027.dominio.entidades;

import java.time.LocalDateTime;

public class OrdenLavado {

	private int id;
	private LocalDateTime fechaIngreso;
	private LocalDateTime fechaSalida;
	private String estado;
	private String observaciones;
	private Integer vehiculoId;
	private Integer empleadoId;

	public OrdenLavado() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public LocalDateTime getFechaIngreso() {
		return fechaIngreso;
	}

	public void setFechaIngreso(LocalDateTime fechaIngreso) {
		this.fechaIngreso = fechaIngreso;
	}

	public LocalDateTime getFechaSalida() {
		return fechaSalida;
	}

	public void setFechaSalida(LocalDateTime fechaSalida) {
		this.fechaSalida = fechaSalida;
	}

	public String getEstado() {
		return estado;
	}

	public void setEstado(String estado) {
		this.estado = estado;
	}

	public String getObservaciones() {
		return observaciones;
	}

	public void setObservaciones(String observaciones) {
		this.observaciones = observaciones;
	}

	public Integer getVehiculoId() {
		return vehiculoId;
	}

	public void setVehiculoId(Integer vehiculoId) {
		this.vehiculoId = vehiculoId;
	}

	public Integer getEmpleadoId() {
		return empleadoId;
	}

	public void setEmpleadoId(Integer empleadoId) {
		this.empleadoId = empleadoId;
	}

	@Override
	public String toString() {
		return "OrdenLavado [id=" + id + ", fechaIngreso=" + fechaIngreso + ", fechaSalida=" + fechaSalida + ", estado="
				+ estado + ", observaciones=" + observaciones + ", vehiculoId=" + vehiculoId + ", empleadoId="
				+ empleadoId + "]";
	}

}
