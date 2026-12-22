package com.uisrael.carwash2027.dominio.repositorio;

import java.util.List;
import java.util.Optional;
import com.uisrael.carwash2027.dominio.entidades.Tarifa;

public interface ITarifaRepositorio {
	
	Tarifa guardar(Tarifa tarifa);

	Optional<Tarifa> buscarPorId(int id);

	List<Tarifa> listarTodos();

	void eliminar(int id);
}
