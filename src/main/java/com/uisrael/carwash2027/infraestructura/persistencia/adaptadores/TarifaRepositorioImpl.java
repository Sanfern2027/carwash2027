package com.uisrael.carwash2027.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.carwash2027.dominio.entidades.Tarifa;
import com.uisrael.carwash2027.dominio.repositorio.ITarifaRepositorio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.TarifaEntity;
import com.uisrael.carwash2027.infraestructura.persistencia.mapeadores.ITarifaEntityPojoMapper;
import com.uisrael.carwash2027.infraestructura.repositorios.ITarifaJpaRepositorio;

public class TarifaRepositorioImpl implements ITarifaRepositorio {

	private final ITarifaJpaRepositorio jpaRepositorio;
	private final ITarifaEntityPojoMapper entityMapper;

	public TarifaRepositorioImpl(ITarifaJpaRepositorio jpaRepositorio, ITarifaEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Tarifa guardar(Tarifa tarifa) {
		TarifaEntity entity = entityMapper.toEntity(tarifa);
		TarifaEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Tarifa> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<Tarifa> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}

}
