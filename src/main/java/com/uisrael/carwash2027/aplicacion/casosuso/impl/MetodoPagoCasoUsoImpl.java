package com.uisrael.carwash2027.aplicacion.casosuso.impl;

import java.util.List;

import com.uisrael.carwash2027.aplicacion.casosuso.entrada.IMetodoPagoCasoUso;
import com.uisrael.carwash2027.dominio.entidades.MetodoPago;
import com.uisrael.carwash2027.dominio.repositorio.IMetodoPagoRepositorio;

public class MetodoPagoCasoUsoImpl implements IMetodoPagoCasoUso {

	private final IMetodoPagoRepositorio repositorio;

	public MetodoPagoCasoUsoImpl(IMetodoPagoRepositorio repositorio) {
		this.repositorio = repositorio;
	}

	@Override
	public MetodoPago guardar(MetodoPago metodoPago) {
		return repositorio.guardar(metodoPago);
	}

	@Override
	public MetodoPago buscarPorId(int id) {
		return repositorio.buscarPorId(id).orElseThrow(() -> new RuntimeException("MetodoPago no encontrado"));
	}

	@Override
	public List<MetodoPago> listarTodos() {
		return repositorio.listarTodos();
	}

	@Override
	public void eliminar(int id) {
		repositorio.eliminar(id);
	}

}