package com.uisrael.carwash2027.presentacion.dto;


import lombok.Data;

@Data
public class ClienteResponseDTO {
	
	private int id;
	private String cedula;
	private String nombre;
	private String telefono;
	private String correo;
}
