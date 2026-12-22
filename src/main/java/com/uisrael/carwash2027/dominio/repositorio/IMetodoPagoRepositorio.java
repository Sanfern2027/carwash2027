package com.uisrael.carwash2027.dominio.repositorio;

import java.util.List;
import java.util.Optional;
import com.uisrael.carwash2027.dominio.entidades.MetodoPago;

public interface IMetodoPagoRepositorio {
	
	MetodoPago guardar(MetodoPago metodoPago);

	Optional<MetodoPago> buscarPorId(int id);

	List<MetodoPago> listarTodos();

	void eliminar(int id);
}