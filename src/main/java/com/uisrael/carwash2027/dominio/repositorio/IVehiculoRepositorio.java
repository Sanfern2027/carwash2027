package com.uisrael.carwash2027.dominio.repositorio;

import java.util.List;
import java.util.Optional;
import com.uisrael.carwash2027.dominio.entidades.Vehiculo;

public interface IVehiculoRepositorio {
	
	Vehiculo guardar(Vehiculo vehiculo);

	Optional<Vehiculo> buscarPorId(int id);

	List<Vehiculo> listarTodos();

	void eliminar(int id);
}