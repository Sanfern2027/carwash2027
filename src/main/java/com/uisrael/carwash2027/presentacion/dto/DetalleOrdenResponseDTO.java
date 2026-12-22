package com.uisrael.carwash2027.presentacion.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class DetalleOrdenResponseDTO {
	private int id;
	private int ordenId;
	private int tarifaId;
	private BigDecimal subtotal;
}