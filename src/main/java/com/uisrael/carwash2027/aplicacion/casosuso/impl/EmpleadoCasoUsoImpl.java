package com.uisrael.carwash2027.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.carwash2027.aplicacion.casosuso.entrada.IEmpleadoCasoUso;
import com.uisrael.carwash2027.dominio.entidades.Empleado;
import com.uisrael.carwash2027.dominio.repositorio.IEmpleadoRepositorio;

public class EmpleadoCasoUsoImpl implements IEmpleadoCasoUso {

	private final IEmpleadoRepositorio repositorio;

	public EmpleadoCasoUsoImpl(IEmpleadoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public Empleado guardar(Empleado empleado) {
		return repositorio.guardar(empleado);
	}

	@Override
	public Empleado buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("Empleado no encontrado"));
	}

	@Override
	public List<Empleado> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
	}

}
