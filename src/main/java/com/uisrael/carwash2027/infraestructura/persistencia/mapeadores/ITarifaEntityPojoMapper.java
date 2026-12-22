package com.uisrael.carwash2027.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.carwash2027.dominio.entidades.Tarifa;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.TarifaEntity;

@Mapper(componentModel = "spring")
public interface ITarifaEntityPojoMapper {
    Tarifa toDominio(TarifaEntity entity);

    TarifaEntity toEntity(Tarifa tarifa);
}