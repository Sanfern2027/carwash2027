package com.uisrael.carwash2027.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.carwash2027.dominio.entidades.MetodoPago;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.MetodoPagoEntity;

@Mapper(componentModel = "spring")
public interface IMetodoPagoEntityPojoMapper {
	MetodoPago toDominio(MetodoPagoEntity entity);

	MetodoPagoEntity toEntity(MetodoPago metodoPago);
}