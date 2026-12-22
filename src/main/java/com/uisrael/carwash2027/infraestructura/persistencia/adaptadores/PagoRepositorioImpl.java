package com.uisrael.carwash2027.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.carwash2027.dominio.entidades.Pago;
import com.uisrael.carwash2027.dominio.repositorio.IPagoRepositorio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.PagoEntity;
import com.uisrael.carwash2027.infraestructura.persistencia.mapeadores.IPagoEntityPojoMapper;
import com.uisrael.carwash2027.infraestructura.repositorios.IPagoJpaRepositorio;

public class PagoRepositorioImpl implements IPagoRepositorio {

	private final IPagoJpaRepositorio jpaRepositorio;
	private final IPagoEntityPojoMapper entityMapper;

	public PagoRepositorioImpl(IPagoJpaRepositorio jpaRepositorio, IPagoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Pago guardar(Pago pago) {
		PagoEntity entity = entityMapper.toEntity(pago);
		PagoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Pago> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<Pago> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}
}