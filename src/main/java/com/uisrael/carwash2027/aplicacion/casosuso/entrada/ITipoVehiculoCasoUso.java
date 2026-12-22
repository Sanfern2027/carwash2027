package com.uisrael.carwash2027.aplicacion.casosuso.entrada;

import java.util.List;


import com.uisrael.carwash2027.dominio.entidades.TipoVehiculo;

public interface ITipoVehiculoCasoUso {
	TipoVehiculo guardar(TipoVehiculo tipoVehiculo);

	TipoVehiculo buscarPorId(int id);

	List<TipoVehiculo> listarTodos();

	void eliminar(int id);
}