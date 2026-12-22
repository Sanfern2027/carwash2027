package com.uisrael.carwash2027.dominio.entidades;

public class Empleado {

	private int id;
	private String cedula;
	private String nombre;
	private String cargo;
	private Boolean activo;

	public Empleado() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getCedula() {
		return cedula;
	}

	public void setCedula(String cedula) {
		this.cedula = cedula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getCargo() {
		return cargo;
	}

	public void setCargo(String cargo) {
		this.cargo = cargo;
	}

	public Boolean getActivo() {
		return activo;
	}

	public void setActivo(Boolean activo) {
		this.activo = activo;
	}

	@Override
	public String toString() {
		return "Empleado [id=" + id + ", cedula=" + cedula + ", nombre=" + nombre + ", cargo=" + cargo + ", activo="
				+ activo + "]";
	}

}