package com.uisrael.carwash2027.aplicacion.casosuso.entrada;

import java.util.List;


import com.uisrael.carwash2027.dominio.entidades.Pago;

public interface IPagoCasoUso {
	Pago guardar(Pago pago);

	Pago buscarPorId(int id);

	List<Pago> listarTodos();

	void eliminar(int id);
}
