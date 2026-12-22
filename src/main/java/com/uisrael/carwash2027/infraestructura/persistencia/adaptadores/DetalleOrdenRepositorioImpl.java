package com.uisrael.carwash2027.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.carwash2027.dominio.entidades.DetalleOrden;
import com.uisrael.carwash2027.dominio.repositorio.IDetalleOrdenRepositorio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.DetalleOrdenEntity;
import com.uisrael.carwash2027.infraestructura.persistencia.mapeadores.IDetalleOrdenEntityPojoMapper;
import com.uisrael.carwash2027.infraestructura.repositorios.IDetalleOrdenJpaRepositorio;

public class DetalleOrdenRepositorioImpl implements IDetalleOrdenRepositorio {

	private final IDetalleOrdenJpaRepositorio jpaRepositorio;
	private final IDetalleOrdenEntityPojoMapper entityMapper;

	public DetalleOrdenRepositorioImpl(IDetalleOrdenJpaRepositorio jpaRepositorio,
			IDetalleOrdenEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public DetalleOrden guardar(DetalleOrden detalleOrden) {
		DetalleOrdenEntity entity = entityMapper.toEntity(detalleOrden);
		DetalleOrdenEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<DetalleOrden> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<DetalleOrden> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}

}
