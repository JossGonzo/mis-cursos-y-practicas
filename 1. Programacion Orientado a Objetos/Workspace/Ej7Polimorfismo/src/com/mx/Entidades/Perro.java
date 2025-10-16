package com.mx.Entidades;

public class Perro extends Animal{

	public Perro(String nombre, String color, String tamanio, String tipoReproduccion) {
		super(nombre, color, tamanio, tipoReproduccion);
	}

	@Override
	public void hacerSonido() {
		System.out.println("El perro hace gua!");
	}

	
}
