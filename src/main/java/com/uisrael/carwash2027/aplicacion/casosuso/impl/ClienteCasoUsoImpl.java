package com.uisrael.carwash2027.aplicacion.casosuso.impl;

import java.util.List;


import com.uisrael.carwash2027.aplicacion.casosuso.entrada.IClienteCasoUso;
import com.uisrael.carwash2027.dominio.entidades.Cliente;
import com.uisrael.carwash2027.dominio.repositorio.IClienteRepositorio;

public class ClienteCasoUsoImpl implements IClienteCasoUso {

	private final IClienteRepositorio repositorio;

	public ClienteCasoUsoImpl(IClienteRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Cliente guardar(Cliente cliente) {
		return repositorio.guardar(cliente);
	}

	@Override
	public Cliente buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
	}

	@Override
	public List<Cliente> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
	}

}
