package com.uisrael.carwash2027.dominio.repositorio;

import java.util.List;
import java.util.Optional;
import com.uisrael.carwash2027.dominio.entidades.DetalleOrden;

public interface IDetalleOrdenRepositorio {
	
	DetalleOrden guardar(DetalleOrden detalleOrden);

	Optional<DetalleOrden> buscarPorId(int id);

	List<DetalleOrden> listarTodos();

	void eliminar(int id);
}