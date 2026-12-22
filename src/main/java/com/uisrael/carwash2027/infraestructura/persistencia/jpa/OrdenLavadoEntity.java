package com.uisrael.carwash2027.infraestructura.persistencia.jpa;

import java.io.Serializable;
import java.time.LocalDateTime;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "ordenes_lavado")
public class OrdenLavadoEntity implements Serializable {

	private static final long serialVersionUID = 1L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	private LocalDateTime fechaIngreso;
	private LocalDateTime fechaSalida;
	private String estado;
	private String observaciones;
	private Integer vehiculoId;
	private Integer empleadoId;
}