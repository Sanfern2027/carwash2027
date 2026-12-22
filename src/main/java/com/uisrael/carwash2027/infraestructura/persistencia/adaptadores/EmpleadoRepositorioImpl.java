package com.uisrael.carwash2027.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.carwash2027.dominio.entidades.Empleado;
import com.uisrael.carwash2027.dominio.repositorio.IEmpleadoRepositorio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.EmpleadoEntity;
import com.uisrael.carwash2027.infraestructura.persistencia.mapeadores.IEmpleadoEntityPojoMapper;
import com.uisrael.carwash2027.infraestructura.repositorios.IEmpleadoJpaRepositorio;

public class EmpleadoRepositorioImpl implements IEmpleadoRepositorio {

	private final IEmpleadoJpaRepositorio jpaRepositorio;
	private final IEmpleadoEntityPojoMapper entityMapper;

	public EmpleadoRepositorioImpl(IEmpleadoJpaRepositorio jpaRepositorio, IEmpleadoEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Empleado guardar(Empleado empleado) {
		EmpleadoEntity entity = entityMapper.toEntity(empleado);
		EmpleadoEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Empleado> buscarPorId(int id) {
		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<Empleado> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);
	}

}