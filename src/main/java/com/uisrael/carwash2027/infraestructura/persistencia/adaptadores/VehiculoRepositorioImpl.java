package com.uisrael.carwash2027.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.carwash2027.dominio.entidades.Vehiculo;
import com.uisrael.carwash2027.dominio.repositorio.IVehiculoRepositorio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.VehiculoEntity;
import com.uisrael.carwash2027.infraestructura.persistencia.mapeadores.IVehiculoEntityPojoMapper;
import com.uisrael.carwash2027.infraestructura.repositorios.IVehiculoJpaRepositorio;

public class VehiculoRepositorioImpl implements IVehiculoRepositorio {

	private final IVehiculoJpaRepositorio jpaRepositorio;
	private final IVehiculoEntityPojoMapper entityMapper;

	public VehiculoRepositorioImpl(IVehiculoJpaRepositorio jpaRepositorio, IVehiculoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Vehiculo guardar(Vehiculo vehiculo) {
		VehiculoEntity entity = entityMapper.toEntity(vehiculo);
		VehiculoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Vehiculo> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<Vehiculo> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}

}