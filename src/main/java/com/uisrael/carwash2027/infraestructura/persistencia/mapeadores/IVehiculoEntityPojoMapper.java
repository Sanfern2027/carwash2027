package com.uisrael.carwash2027.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.carwash2027.dominio.entidades.Vehiculo;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.VehiculoEntity;

@Mapper(componentModel = "spring")
public interface IVehiculoEntityPojoMapper {
    Vehiculo toDominio(VehiculoEntity entity);

    VehiculoEntity toEntity(Vehiculo vehiculo);
}
