package com.uisrael.carwash2027.infraestructura.persistencia.adaptadores;

import java.util.List;
import java.util.Optional;

import com.uisrael.carwash2027.dominio.entidades.Cliente;
import com.uisrael.carwash2027.dominio.repositorio.IClienteRepositorio;
import com.uisrael.carwash2027.infraestructura.persistencia.jpa.ClienteEntity;
import com.uisrael.carwash2027.infraestructura.persistencia.mapeadores.IClienteEntityPojoMapper;
import com.uisrael.carwash2027.infraestructura.repositorios.IClienteJpaRepositorio;

public class ClienteRepositorioImpl implements IClienteRepositorio {

	private final IClienteJpaRepositorio jpaRepositorio;
	private final IClienteEntityPojoMapper entityMapper;

	public ClienteRepositorioImpl(IClienteJpaRepositorio jpaRepositorio, IClienteEntityPojoMapper entityMapper) {
		this.jpaRepositorio = jpaRepositorio;
		this.entityMapper = entityMapper;
	}

	@Override
	public Cliente guardar(Cliente cliente) {
		ClienteEntity entity = entityMapper.toEntity(cliente);
		ClienteEntity guardado = jpaRepositorio.save(entity);
		return entityMapper.toDominio(guardado);
	}

	@Override
	public Optional<Cliente> buscarPorId(int id) {

		return jpaRepositorio.findById(id).map(entityMapper::toDominio);
	}

	@Override
	public List<Cliente> listarTodos() {
		return jpaRepositorio.findAll().stream().map(entityMapper::toDominio).toList();
	}

	@Override
	public void eliminar(int id) {
		jpaRepositorio.deleteById(id);

	}

}
