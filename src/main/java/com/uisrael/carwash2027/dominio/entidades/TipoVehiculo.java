package com.uisrael.carwash2027.dominio.entidades;

public class TipoVehiculo {

	private int id;
	private String nombre;

	public TipoVehiculo() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	@Override
	public String toString() {
		return "TipoVehiculo [id=" + id + ", nombre=" + nombre + "]";
	}

}
