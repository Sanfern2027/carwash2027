package com.uisrael.carwash2027.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.carwash2027.dominio.entidades.OrdenLavado;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.OrdenLavadoEntity;

@Mapper(componentModel = "spring")
public interface IOrdenLavadoEntityPojoMapper {
	OrdenLavado toDominio(OrdenLavadoEntity entity);

	OrdenLavadoEntity toEntity(OrdenLavado ordenLavado);
}
