package com.uisrael.carwash2027.presentacion.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

@Data
public class PagoResponseDTO {
	private int id;
	private int ordenId;
	private int metodoPagoId;
	private LocalDateTime fechaPago;
	private BigDecimal montoTotal;
}