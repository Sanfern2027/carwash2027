package com.uisrael.carwash2027.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.carwash2027.dominio.entidades.MetodoPago;
import com.uisrael.carwash2027.dominio.repositorio.IMetodoPagoRepositorio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.MetodoPagoEntity;
import com.uisrael.carwash2027.infraestructura.persistencia.mapeadores.IMetodoPagoEntityPojoMapper;
import com.uisrael.carwash2027.infraestructura.repositorios.IMetodoPagoJpaRepositorio;

public class MetodoPagoRepositorioImpl implements IMetodoPagoRepositorio {

	private final IMetodoPagoJpaRepositorio jpaRepositorio;
	private final IMetodoPagoEntityPojoMapper entityMapper;

	public MetodoPagoRepositorioImpl(IMetodoPagoJpaRepositorio jpaRepositorio,
			IMetodoPagoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public MetodoPago guardar(MetodoPago metodoPago) {
		MetodoPagoEntity entity = entityMapper.toEntity(metodoPago);
		MetodoPagoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<MetodoPago> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<MetodoPago> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}

}