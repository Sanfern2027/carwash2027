package com.uisrael.carwash2027.dominio.repositorio;

import java.util.List;
import java.util.Optional;
import com.uisrael.carwash2027.dominio.entidades.Pago;

public interface IPagoRepositorio {
	
	Pago guardar(Pago pago);

	Optional<Pago> buscarPorId(int id);

	List<Pago> listarTodos();

	void eliminar(int id);
}
