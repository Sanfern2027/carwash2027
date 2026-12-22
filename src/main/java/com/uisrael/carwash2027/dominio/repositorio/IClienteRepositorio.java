package com.uisrael.carwash2027.dominio.repositorio;

import java.util.List;
import java.util.Optional;
import com.uisrael.carwash2027.dominio.entidades.Cliente;

public interface IClienteRepositorio {
	
	Cliente guardar(Cliente cliente);

	Optional<Cliente> buscarPorId(int id);

	List<Cliente> listarTodos();

	void eliminar(int id);
}