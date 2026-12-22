package com.uisrael.carwash2027.presentacion.dto;

import java.math.BigDecimal;
import lombok.Data;

@Data
public class DetalleOrdenRequestDTO {
	private int ordenId;
	private int tarifaId;
	private BigDecimal subtotal;
}
