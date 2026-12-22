package com.uisrael.carwash2027.aplicacion.casosuso.entrada;

import java.util.List;

import com.uisrael.carwash2027.dominio.entidades.Servicio;

public interface IServicioCasoUso {
	Servicio guardar(Servicio servicio);

	Servicio buscarPorId(int id);

	List<Servicio> listarTodos();

	void eliminar(int id);
}