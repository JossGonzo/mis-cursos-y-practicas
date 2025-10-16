package com.mx.Casa;

public interface IMetodos {

	/* Declaracion de metodos del CRUD
	 * 
	 * C --> CREATE -> Guardar
	 * R --> READ	-> Leer o Buscar
	 * U --> UPDATE -> Actualizar o Editar
	 * D --> DELETE -> Eliminar
	 * */
	
	public void guardar(Casa casa);
	
	public Casa buscar(int indice);
	
	public void editar(int indice, Casa casa);
	
	public void eliminar(int indice);
	
	public void mostrar();
}