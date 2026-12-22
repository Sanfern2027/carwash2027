package com.uisrael.carwash2027.dominio.repositorio;

import java.util.List;
import java.util.Optional;
import com.uisrael.carwash2027.dominio.entidades.Servicio;

public interface IServicioRepositorio {
	
	Servicio guardar(Servicio servicio);

	Optional<Servicio> buscarPorId(int id);

	List<Servicio> listarTodos();

	void eliminar(int id);
}