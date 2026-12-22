package com.uisrael.carwash2027.aplicacion.casosuso.entrada;

import java.util.List;


import com.uisrael.carwash2027.dominio.entidades.Vehiculo;

public interface IVehiculoCasoUso {
	Vehiculo guardar(Vehiculo vehiculo);

	Vehiculo buscarPorId(int id);

	List<Vehiculo> listarTodos();

	void eliminar(int id);
}