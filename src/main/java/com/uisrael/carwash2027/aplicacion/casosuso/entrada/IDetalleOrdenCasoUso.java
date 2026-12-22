package com.uisrael.carwash2027.aplicacion.casosuso.entrada;

import java.util.List;


import com.uisrael.carwash2027.dominio.entidades.DetalleOrden;

public interface IDetalleOrdenCasoUso {
	DetalleOrden guardar(DetalleOrden detalleOrden);

	DetalleOrden buscarPorId(int id);

	List<DetalleOrden> listarTodos();

	void eliminar(int id);
}