package com.uisrael.carwash2027.dominio.repositorio;

import java.util.List;
import java.util.Optional;
import com.uisrael.carwash2027.dominio.entidades.OrdenLavado;

public interface IOrdenLavadoRepositorio {
	
	OrdenLavado guardar(OrdenLavado ordenLavado);

	Optional<OrdenLavado> buscarPorId(int id);

	List<OrdenLavado> listarTodos();

	void eliminar(int id);
}
