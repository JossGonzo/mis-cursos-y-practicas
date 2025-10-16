package com.mx.Lavadora;

import java.util.HashMap;

public class Implementacion implements Metodos{
	
	/*		SINTAXIS	 
	 * 
	 * HashMap<KeyDataType, ValueDataType> nombreHashMap = new HashMap<>();
	 *  
	 *  HashMap 	--> Libreria HashMap de java.util
	 *  KeyDataType --> Clase Contenedora del tipo de dato primitivo de la Clave.
	 *  ValueDataType > Clase Contenedora del tipo de dato primitivo de la Valor.
	 *  nombreHashMap > Es el nombre del HashMap
	 *  new 		--> Es la palabra recervada y obligatoria para crear una nueva
	 *  				instancia de HashMap
	 *  HashMap<>() --> Llamada al constructor por defecto del HashMap.
	 * */
	
	// Declaracion de HashMap --> Sintaxis.
	HashMap<Integer, Lavadora> hash = new HashMap<Integer, Lavadora>();
	
	// Utilizamos el metodo PUT para agregar valores al HashMap
	@Override
	public void guardar(Lavadora lavadora) {
		hash.put(lavadora.getClave(), lavadora);
	}
	
	// Metodo GET
	@Override
	public Lavadora buscar(Lavadora lavadora) {
		return hash.get(lavadora.getClave());
	}

	// Metodo REPLACE
	@Override
	public void editar(Lavadora lavadora) {
		hash.replace(lavadora.getClave(), lavadora);
	}

	// Metodo REMOVE
	@Override
	public void eliminar(Lavadora lavadora) {
		hash.remove(lavadora.getClave());
	}

	@Override
	public void mostrar() {
		System.out.println(hash);
	}
	
	// Metodos personalizados.
	public void contar() {
		System.out.println("El hashMap contiene: " + hash.size() + " lavadoras.");
	}
	
	// Opcion 1, retorno de un conjunto de objetos
	public HashMap<Integer, Lavadora> buscarPorMarca(String marca) {
		HashMap<Integer, Lavadora> hashAux = new HashMap<>();
		
		for(Lavadora lavadora : hash.values()) {
			if(lavadora.getMarca().equalsIgnoreCase(marca)) {
				hashAux.put(lavadora.getClave(), lavadora);
			}
		} 
		return hashAux;
	}
	  
	// Opcion 2, retorno de un unico objeto
	public Lavadora buscarPorMarca2(String marca) {
		for(Lavadora lavadora : hash.values()) {
			if(lavadora.getMarca().equalsIgnoreCase(marca)) {
				return lavadora;
			}
		}
		return null;
	}
	
	// Opcion 3, imprecion de los datos que coincidan.
	public void buscarPorMarca3(String marca) {
		for(Lavadora lavadora : hash.values()) {
			if(lavadora.getMarca().equalsIgnoreCase(marca)) {
				System.out.println(lavadora);
			}
		}
	}
	
	public void eliminarPorMarca(String marca){
		HashMap<Integer, Lavadora> hashAux = buscarPorMarca(marca);
		
		System.out.println(hashAux);
		
		for(Lavadora lav : hash.values()) {
			for(Lavadora aux : hashAux.values()) {
				if(lav.getMarca().equals(aux.getMarca())) {
					hash.remove(lav.getClave());
				}
			}
		}
	}
	
	public void eliminarPorMarca2(String marca){
		HashMap<Integer, Lavadora> hashAux = buscarPorMarca(marca);

		for(Lavadora lav : hashAux.values()) {
			
			if(hash.containsKey(lav.getClave())) {
				hash.remove(lav.getClave());
			}
			
		}
	}
	
	public void eliminarPorMarca3(String marca) {
		HashMap<Integer, Lavadora> hashAux = buscarPorMarca(marca);
		/*
			for (Lavadora lav : hashAux.values()) {
				hash.remove(lav.getClave());
			}
		*/
		for (int key : hashAux.keySet()) {
			hash.remove(key);
		}
	}
	
}















