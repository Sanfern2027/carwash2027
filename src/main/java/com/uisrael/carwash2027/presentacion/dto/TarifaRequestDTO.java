package com.uisrael.carwash2027.presentacion.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class TarifaRequestDTO {
	private int tipoVehiculoId;
	private int servicioId;
	private BigDecimal precio;
}