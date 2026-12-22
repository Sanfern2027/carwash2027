package com.uisrael.carwash2027.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.carwash2027.aplicacion.casosuso.entrada.IDetalleOrdenCasoUso;
import com.uisrael.carwash2027.dominio.entidades.DetalleOrden;
import com.uisrael.carwash2027.dominio.repositorio.IDetalleOrdenRepositorio;

public class DetalleOrdenCasoUsoImpl implements IDetalleOrdenCasoUso {

	private final IDetalleOrdenRepositorio repositorio;

	public DetalleOrdenCasoUsoImpl(IDetalleOrdenRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public DetalleOrden guardar(DetalleOrden detalleOrden) {
		return repositorio.guardar(detalleOrden);
	}

	@Override
	public DetalleOrden buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("DetalleOrden no encontrado"));
	}

	@Override
	public List<DetalleOrden> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
	}

}