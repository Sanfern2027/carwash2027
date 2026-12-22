package com.uisrael.carwash2027.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.carwash2027.aplicacion.casosuso.entrada.IVehiculoCasoUso;
import com.uisrael.carwash2027.dominio.entidades.Vehiculo;
import com.uisrael.carwash2027.dominio.repositorio.IVehiculoRepositorio;

public class VehiculoCasoUsoImpl implements IVehiculoCasoUso {

	private final IVehiculoRepositorio repositorio;

	public VehiculoCasoUsoImpl(IVehiculoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Vehiculo guardar(Vehiculo vehiculo) {
		return repositorio.guardar(vehiculo);
	}

	@Override
	public Vehiculo buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("Vehiculo no encontrado"));
	}

	@Override
	public List<Vehiculo> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
	}

}
