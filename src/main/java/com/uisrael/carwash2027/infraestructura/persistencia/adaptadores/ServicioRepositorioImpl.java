package com.uisrael.carwash2027.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.carwash2027.dominio.entidades.Servicio;
import com.uisrael.carwash2027.dominio.repositorio.IServicioRepositorio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.ServicioEntity;
import com.uisrael.carwash2027.infraestructura.persistencia.mapeadores.IServicioEntityPojoMapper;
import com.uisrael.carwash2027.infraestructura.repositorios.IServicioJpaRepositorio;

public class ServicioRepositorioImpl implements IServicioRepositorio {

	private final IServicioJpaRepositorio jpaRepositorio;
	private final IServicioEntityPojoMapper entityMapper;

	public ServicioRepositorioImpl(IServicioJpaRepositorio jpaRepositorio, IServicioEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Servicio guardar(Servicio servicio) {
		ServicioEntity entity = entityMapper.toEntity(servicio);
		ServicioEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Servicio> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<Servicio> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}

}