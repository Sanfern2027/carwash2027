package com.uisrael.carwash2027.aplicacion.casosuso.entrada;

import java.util.List;


import com.uisrael.carwash2027.dominio.entidades.Cliente;

public interface IClienteCasoUso {
	
	Cliente guardar(Cliente cliente);

	Cliente buscarPorId(int id);

	List<Cliente> listarTodos();

	void eliminar(int id);

}
