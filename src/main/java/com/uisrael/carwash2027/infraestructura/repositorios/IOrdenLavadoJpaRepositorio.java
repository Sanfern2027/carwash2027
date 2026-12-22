package com.uisrael.carwash2027.infraestructura.repositorios;

import org.springframework.data.jpa.repository.JpaRepository;

import com.uisrael.carwash2027.infraestructura.persistencia.jpa.OrdenLavadoEntity;

public interface IOrdenLavadoJpaRepositorio extends JpaRepository<OrdenLavadoEntity, Integer>{

}
