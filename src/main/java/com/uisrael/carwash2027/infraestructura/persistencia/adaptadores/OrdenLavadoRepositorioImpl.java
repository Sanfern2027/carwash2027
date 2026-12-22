package com.uisrael.carwash2027.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.carwash2027.dominio.entidades.OrdenLavado;
import com.uisrael.carwash2027.dominio.repositorio.IOrdenLavadoRepositorio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.OrdenLavadoEntity;
import com.uisrael.carwash2027.infraestructura.persistencia.mapeadores.IOrdenLavadoEntityPojoMapper;
import com.uisrael.carwash2027.infraestructura.repositorios.IOrdenLavadoJpaRepositorio;

public class OrdenLavadoRepositorioImpl implements IOrdenLavadoRepositorio {

	private final IOrdenLavadoJpaRepositorio jpaRepositorio;
	private final IOrdenLavadoEntityPojoMapper entityMapper;

	public OrdenLavadoRepositorioImpl(IOrdenLavadoJpaRepositorio jpaRepositorio,
			IOrdenLavadoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public OrdenLavado guardar(OrdenLavado ordenLavado) {
		OrdenLavadoEntity entity = entityMapper.toEntity(ordenLavado);
		OrdenLavadoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<OrdenLavado> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<OrdenLavado> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}

}