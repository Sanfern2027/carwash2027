package com.uisrael.carwash2027.aplicacion.casosuso.entrada;

import java.util.List;


import com.uisrael.carwash2027.dominio.entidades.Empleado;

public interface IEmpleadoCasoUso {
	Empleado guardar(Empleado empleado);

	Empleado buscarPorId(int id);

	List<Empleado> listarTodos();

	void eliminar(int id);
}