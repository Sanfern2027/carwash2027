package com.uisrael.carwash2027.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.carwash2027.dominio.entidades.Pago;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.PagoEntity;

@Mapper(componentModel = "spring")
public interface IPagoEntityPojoMapper {
    Pago toDominio(PagoEntity entity);

    PagoEntity toEntity(Pago pago);
}