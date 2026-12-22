package com.uisrael.carwash2027.presentacion.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class ClienteRequestDTO {
	private int id;
	private String cedula;
	@NotBlank
	private String nombre;
	private String telefono;
	private String correo;
}
