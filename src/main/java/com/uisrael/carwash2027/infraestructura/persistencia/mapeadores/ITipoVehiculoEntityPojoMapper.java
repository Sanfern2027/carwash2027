package com.uisrael.carwash2027.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.carwash2027.dominio.entidades.TipoVehiculo;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.TipoVehiculoEntity;

@Mapper(componentModel = "spring")
public interface ITipoVehiculoEntityPojoMapper {
    TipoVehiculo toDominio(TipoVehiculoEntity entity);

    TipoVehiculoEntity toEntity(TipoVehiculo tipoVehiculo);
}