package com.uisrael.carwash2027.dominio.repositorio;

import java.util.List;
import java.util.Optional;
import com.uisrael.carwash2027.dominio.entidades.TipoVehiculo;

public interface ITipoVehiculoRepositorio {
	
	TipoVehiculo guardar(TipoVehiculo tipoVehiculo);

	Optional<TipoVehiculo> buscarPorId(int id);

	List<TipoVehiculo> listarTodos();

	void eliminar(int id);
}
