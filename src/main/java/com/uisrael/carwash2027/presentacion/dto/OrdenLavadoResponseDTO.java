package com.uisrael.carwash2027.presentacion.dto;

import java.time.LocalDateTime;
import lombok.Data;

@Data
public class OrdenLavadoResponseDTO {
	private int id;
	private LocalDateTime fechaIngreso;
	private LocalDateTime fechaSalida;
	private String estado;
	private String observaciones;
	private int vehiculoId;
	private int empleadoId;
}