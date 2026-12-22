package com.uisrael.carwash2027.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.carwash2027.aplicacion.casosuso.entrada.IServicioCasoUso;
import com.uisrael.carwash2027.dominio.entidades.Servicio;
import com.uisrael.carwash2027.dominio.repositorio.IServicioRepositorio;

public class ServicioCasoUsoImpl implements IServicioCasoUso {

	private final IServicioRepositorio repositorio;

	public ServicioCasoUsoImpl(IServicioRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Servicio guardar(Servicio servicio) {
		return repositorio.guardar(servicio);
	}

	@Override
	public Servicio buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("Servicio no encontrado"));
	}

	@Override
	public List<Servicio> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
	}

}