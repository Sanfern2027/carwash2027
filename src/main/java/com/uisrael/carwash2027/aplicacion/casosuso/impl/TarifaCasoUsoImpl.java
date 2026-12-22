package com.uisrael.carwash2027.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.carwash2027.aplicacion.casosuso.entrada.ITarifaCasoUso;
import com.uisrael.carwash2027.dominio.entidades.Tarifa;
import com.uisrael.carwash2027.dominio.repositorio.ITarifaRepositorio;

public class TarifaCasoUsoImpl implements ITarifaCasoUso {

	private final ITarifaRepositorio repositorio;

	public TarifaCasoUsoImpl(ITarifaRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Tarifa guardar(Tarifa tarifa) {
		return repositorio.guardar(tarifa);
	}

	@Override
	public Tarifa buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("Tarifa no encontrada"));
	}

	@Override
	public List<Tarifa> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
	}

}