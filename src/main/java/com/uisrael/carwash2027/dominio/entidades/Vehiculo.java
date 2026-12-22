package com.uisrael.carwash2027.dominio.entidades;

public class Vehiculo {

	private int id;
	private String placa;
	private String marca;
	private String modelo;
	private String color;
	private int clienteId;
	private int tipoVehiculoId;

	public Vehiculo() {

	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getPlaca() {
		return placa;
	}

	public void setPlaca(String placa) {
		this.placa = placa;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getClienteId() {
		return clienteId;
	}

	public void setClienteId(int clienteId) {
		this.clienteId = clienteId;
	}

	public int getTipoVehiculoId() {
		return tipoVehiculoId;
	}

	public void setTipoVehiculoId(int tipoVehiculoId) {
		this.tipoVehiculoId = tipoVehiculoId;
	}

	@Override
	public String toString() {
		return "Vehiculo [id=" + id + ", placa=" + placa + ", marca=" + marca + ", modelo=" + modelo + ", color="
				+ color + ", clienteId=" + clienteId + ", tipoVehiculoId=" + tipoVehiculoId + "]";
	}

}
