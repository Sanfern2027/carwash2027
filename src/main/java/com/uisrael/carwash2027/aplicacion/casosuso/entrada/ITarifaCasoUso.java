package com.uisrael.carwash2027.aplicacion.casosuso.entrada;

import java.util.List;


import com.uisrael.carwash2027.dominio.entidades.Tarifa;

public interface ITarifaCasoUso {
	Tarifa guardar(Tarifa tarifa);

	Tarifa buscarPorId(int id);

	List<Tarifa> listarTodos();

	void eliminar(int id);
}