package com.uisrael.carwash2027.presentacion.dto;

import lombok.Data;

@Data
public class VehiculoResponseDTO {
	private int id;
	private String placa;
	private String marca;
	private String modelo;
	private String color;
	private int clienteId;
	private int tipoVehiculoId;
}