package com.uisrael.carwash2027.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.carwash2027.dominio.entidades.Servicio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.ServicioEntity;

@Mapper(componentModel = "spring")
public interface IServicioEntityPojoMapper {
    Servicio toDominio(ServicioEntity entity);

    ServicioEntity toEntity(Servicio servicio);
}
