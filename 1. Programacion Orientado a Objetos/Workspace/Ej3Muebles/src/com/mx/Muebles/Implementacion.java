package com.mx.Muebles;

import java.util.ArrayList;
import java.util.List;

public class Implementacion implements Metodos{

	List<Mueble> lista = new ArrayList<Mueble>();
	
	@Override
	public void guardar(Mueble mueble) {
		lista.add(mueble);
	}

	@Override
	public Mueble buscar(int indice) {
		Mueble buscarMueble = lista.get(indice);
		return buscarMueble;
	}

	@Override
	public void editar(int indice, Mueble mueble) {
		lista.set(indice, mueble);
		
	}

	@Override
	public void eliminar(int indice) {
		lista.remove(indice);		
	}

	@Override
	public void mostrar() {
		if(!lista.isEmpty()) {
			System.out.println(lista);
		} else {
			System.out.println("*****No existen datos para mostrar*****\n");
		}
		
	}
	

	// METODOS PERSONALIZADOS.
	
	//Metodo para contar los registros
	public void contarRegistros() {
		int contador = lista.size();
		if(contador > 0) {
			System.out.println("\n\n La lista contiene: " + contador + " mueble(s).");
		} else {
			System.out.println("\n*****No existen datos almacenados*****\n");
		}
	}

}
