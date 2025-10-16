package com.mx.HashMap;

import java.util.HashMap;

public class Implementacion implements Metodos {

	HashMap<String, Mueble> hash = new HashMap<String, Mueble>();

	@Override
	public void guardar(Mueble mueble) {
		hash.put(mueble.getNombre(), mueble);
	}

	@Override
	public void editar(Mueble mueble) {
		hash.replace(mueble.getNombre(), mueble);

	}

	@Override
	public void eliminar(Mueble mueble) {
		hash.remove(mueble.getNombre());
	}

	@Override
	public Mueble buscar(Mueble mueble) {
		Mueble buscarMueble =  hash.get(mueble.getNombre());
		return buscarMueble;
	}

	@Override
	public void mostrar() {
		System.out.println(hash);
	}
	
	// Metodos personalizados.
		public void contar() {
			System.out.println("El hashMap contiene: " + hash.size() + " muebles.");
		}

}
