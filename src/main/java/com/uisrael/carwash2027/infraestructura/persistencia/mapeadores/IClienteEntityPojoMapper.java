package com.uisrael.carwash2027.infraestructura.persistencia.mapeadores;

import org.mapstruct.Mapper;

import com.uisrael.carwash2027.dominio.entidades.Cliente;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.ClienteEntity;

@Mapper(componentModel = "spring")
public interface IClienteEntityPojoMapper {

	Cliente toDominio(ClienteEntity entity);

	ClienteEntity toEntity(Cliente cliente);

}
