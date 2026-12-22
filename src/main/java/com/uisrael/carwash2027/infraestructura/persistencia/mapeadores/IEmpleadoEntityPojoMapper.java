package com.uisrael.carwash2027.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.carwash2027.dominio.entidades.Empleado;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.EmpleadoEntity;

@Mapper(componentModel = "spring")
public interface IEmpleadoEntityPojoMapper {
	Empleado toDominio(EmpleadoEntity entity);

	EmpleadoEntity toEntity(Empleado empleado);
}
