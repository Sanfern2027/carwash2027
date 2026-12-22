package com.uisrael.carwash2027.aplicacion.casosuso.entrada;

import java.util.List;


import com.uisrael.carwash2027.dominio.entidades.OrdenLavado;

public interface IOrdenLavadoCasoUso {
	OrdenLavado guardar(OrdenLavado ordenLavado);

	OrdenLavado buscarPorId(int id);

	List<OrdenLavado> listarTodos();

	void eliminar(int id);
}