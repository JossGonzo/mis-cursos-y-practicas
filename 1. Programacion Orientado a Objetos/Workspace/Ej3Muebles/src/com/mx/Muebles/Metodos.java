package com.mx.Muebles;

public interface Metodos {
	/* Declaracion de metodos del CRUD
	 * 
	 * C --> CREATE -> Guardar
	 * R --> READ	-> Leer o Buscar
	 * U --> UPDATE -> Actualizar o Editar
	 * D --> DELETE -> Eliminar
	 * */
	
	public void guardar(Mueble mueble);
	
	public Mueble buscar(int indice);
	
	public void editar(int indice, Mueble mueble);
	
	public void eliminar(int indice);
	
	public void mostrar();
}
