package com.uisrael.carwash2027.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.carwash2027.aplicacion.casosuso.entrada.ITipoVehiculoCasoUso;
import com.uisrael.carwash2027.dominio.entidades.TipoVehiculo;
import com.uisrael.carwash2027.dominio.repositorio.ITipoVehiculoRepositorio;

public class TipoVehiculoCasoUsoImpl implements ITipoVehiculoCasoUso {

	private final ITipoVehiculoRepositorio repositorio;

	public TipoVehiculoCasoUsoImpl(ITipoVehiculoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public TipoVehiculo guardar(TipoVehiculo tipoVehiculo) {
		return repositorio.guardar(tipoVehiculo);
	}

	@Override
	public TipoVehiculo buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("TipoVehiculo no encontrado"));
	}

	@Override
	public List<TipoVehiculo> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
	}
}