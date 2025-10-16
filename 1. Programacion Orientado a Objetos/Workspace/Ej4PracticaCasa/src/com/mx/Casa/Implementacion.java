package com.mx.Casa;

import java.util.ArrayList;
import java.util.List;

public class Implementacion implements IMetodos {

	List<Casa> lista = new ArrayList<Casa>();
	
	@Override
	public void guardar(Casa casa) {
		lista.add(casa);
	}

	@Override
	public Casa buscar(int indice) {
		/*Casa casa = lista.get(indice);
		return casa;*/
		
		return lista.get(indice);
	} 

	@Override
	public void editar(int indice, Casa casa) {
		lista.set(indice, casa);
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
		/*
		if(imp.lista.size() > 0) {
			imp.mostrar();
		} else {
			System.out.println("*****No existen datos para mostrar*****\n");
		}*/
	}
	
	// METODOS PERSONALIZADOS.
	
	//Metodo para contar los registros
	public void contarRegistros() {
		int contador = lista.size();
		if(contador > 0) {
			System.out.println("\n\n La lista contiene: " + contador + " casa(s).");
		} else {
			System.out.println("\n*****No existen datos almacenados*****\n");
		}
	}

}
