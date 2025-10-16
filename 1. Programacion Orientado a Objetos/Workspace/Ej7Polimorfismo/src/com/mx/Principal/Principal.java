package com.mx.Principal;

import com.mx.Entidades.Gato;
import com.mx.Entidades.Perro;

public class Principal {

	public static void main(String[] args) {

		Gato gato1 = new Gato("kitty", "amarillo", "pequeño", "viviparo");
		Perro perro1 = new Perro("Manchas", "Gris", "Mediano", "viviparo");

		gato1.hacerSonido();
		perro1.hacerSonido();
	}

}
