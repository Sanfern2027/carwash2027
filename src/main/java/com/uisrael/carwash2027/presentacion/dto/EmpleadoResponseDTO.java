package com.uisrael.carwash2027.presentacion.dto;

import lombok.Data;

@Data
public class EmpleadoResponseDTO {
	private int id;
	private String cedula;
	private String nombre;
	private String cargo;
	private boolean activo;
}