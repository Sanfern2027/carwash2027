package com.uisrael.carwash2027.dominio.repositorio;

import java.util.List;
import java.util.Optional;
import com.uisrael.carwash2027.dominio.entidades.Empleado;

public interface IEmpleadoRepositorio {
	
	Empleado guardar(Empleado empleado);

	Optional<Empleado> buscarPorId(int id);

	List<Empleado> listarTodos();

	void eliminar(int id);
}
