package com.uisrael.carwash2027.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.carwash2027.aplicacion.casosuso.entrada.IOrdenLavadoCasoUso;
import com.uisrael.carwash2027.dominio.entidades.OrdenLavado;
import com.uisrael.carwash2027.dominio.repositorio.IOrdenLavadoRepositorio;

public class OrdenLavadoCasoUsoImpl implements IOrdenLavadoCasoUso {

	private final IOrdenLavadoRepositorio repositorio;

	public OrdenLavadoCasoUsoImpl(IOrdenLavadoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public OrdenLavado guardar(OrdenLavado ordenLavado) {
		return repositorio.guardar(ordenLavado);
	}

	@Override
	public OrdenLavado buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("OrdenLavado no encontrada"));
	}

	@Override
	public List<OrdenLavado> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
	}

}
