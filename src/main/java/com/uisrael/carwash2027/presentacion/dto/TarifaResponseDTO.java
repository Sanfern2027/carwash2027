package com.uisrael.carwash2027.presentacion.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class TarifaResponseDTO {
	private int id;
	private int tipoVehiculoId;
	private int servicioId;
	private BigDecimal precio;
}