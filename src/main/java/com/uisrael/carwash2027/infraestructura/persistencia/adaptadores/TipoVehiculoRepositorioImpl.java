package com.uisrael.carwash2027.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.carwash2027.dominio.entidades.TipoVehiculo;
import com.uisrael.carwash2027.dominio.repositorio.ITipoVehiculoRepositorio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.TipoVehiculoEntity;
import com.uisrael.carwash2027.infraestructura.persistencia.mapeadores.ITipoVehiculoEntityPojoMapper;
import com.uisrael.carwash2027.infraestructura.repositorios.ITipoVehiculoJpaRepositorio;

public class TipoVehiculoRepositorioImpl implements ITipoVehiculoRepositorio {

	private final ITipoVehiculoJpaRepositorio jpaRepositorio;
	private final ITipoVehiculoEntityPojoMapper entityMapper;

	public TipoVehiculoRepositorioImpl(ITipoVehiculoJpaRepositorio jpaRepositorio,
			ITipoVehiculoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public TipoVehiculo guardar(TipoVehiculo tipoVehiculo) {
		TipoVehiculoEntity entity = entityMapper.toEntity(tipoVehiculo);
		TipoVehiculoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<TipoVehiculo> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<TipoVehiculo> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}

}