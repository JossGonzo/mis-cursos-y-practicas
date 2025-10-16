package com.mx.Alumno;

import java.util.ArrayList;
import java.util.List;

public class Principal {

	public static void main(String[] args) {

		// ---------- USO DEL METODO CONSTRUCTOR CON PARAMETROS -----------

		Alumno alum1 = new Alumno(101, "Pedro", "Garza", "Arqutecto", "Pachuca", 24, "AR-801");
		Alumno alum2 = new Alumno(203, "JUAN", "PEREZ", "PSICOLOGO", "CUERNAVACA", 23, "JU-701");
		Alumno alum3 = new Alumno(103, "Jaime", "Perez", "Programador", "Puebla", 19, "COM-102");
		Alumno alum4 = new Alumno(104, "Lu", "Sanchez", "Doctor", "Puebla", 26, "AD-613");
		Alumno alum5 = new Alumno(105, "Luis", "Garcia", "Mecatrónico", "Monterrey", 26, "AR-971");
		Alumno alum6 = new Alumno(106, "Roberto", "Cortez", "Contador", "Orizaba", 23, "CE-601");
		Alumno alum7 = new Alumno(707, "Gustavo", "Vega", "Medicina", "Puebla", 26, "S56");
		Alumno alum8 = new Alumno(102, "BENNY", "GONZALEZ", "INFORMATICA", "MEXICO", 60, "CE-098");

		// Declaracion de una instancia no inicializada (comodin)
		Alumno alum = null;

		// Creacion de la lista
		List<Alumno> lista = new ArrayList<Alumno>();

		// Asignacion de elementos a la lista
		lista.add(alum1);
		lista.add(alum2);
		lista.add(alum3);
		lista.add(alum4);
		lista.add(alum5);
		lista.add(alum6); 
		lista.add(alum7);
		lista.add(alum8);

		// Mostrar los elementos de la lista
		System.out.println(lista);

		/*
		 * Buscar un elemento de la lista ocupando la instancia no inicializada
		 */

		alum = lista.get(0);

		System.out.println(alum);

		// Editar
		alum = lista.get(0); // Se obtiene el elemento de la lista con su respectivo indice
		alum.setApp("Martinez");// Se asigna el valor deseado

		System.out.println(alum); // Impresion de los valores

		System.out.println(lista); // Impresion de la lista con los valores modificados

		// eliminar
		alum = lista.remove(0);
		System.err.println(alum);

		System.out.println(lista);

		// contar los elementos de una lista
		System.out.println("Hay [" + lista.size() + "] alumnos en la lista");

		// eliminar todos los elementos de la lista

		lista.clear();

		// Validar si la lista esta vacia con una condicion
		if (lista.isEmpty()) {
			System.out.println("LISTA VACIA");
		} else {
			System.out.println(lista);
		}

		// Validar si la lista esta vacia con un operador ternario
		System.out.println(lista.isEmpty() ? "lista vacia" : lista);

	}

}
