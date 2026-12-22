package com.uisrael.carwash2027.aplicacion.casosuso.entrada;

import java.util.List;


import com.uisrael.carwash2027.dominio.entidades.MetodoPago;

public interface IMetodoPagoCasoUso {
	MetodoPago guardar(MetodoPago metodoPago);

	MetodoPago buscarPorId(int id);

	List<MetodoPago> listarTodos();

	void eliminar(int id);
}