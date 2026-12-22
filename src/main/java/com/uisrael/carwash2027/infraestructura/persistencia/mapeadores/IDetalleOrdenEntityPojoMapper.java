package com.uisrael.carwash2027.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.carwash2027.dominio.entidades.DetalleOrden;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.DetalleOrdenEntity;

@Mapper(componentModel = "spring")
public interface IDetalleOrdenEntityPojoMapper {
    DetalleOrden toDominio(DetalleOrdenEntity entity); 

    DetalleOrdenEntity toEntity(DetalleOrden detalleOrden);
}