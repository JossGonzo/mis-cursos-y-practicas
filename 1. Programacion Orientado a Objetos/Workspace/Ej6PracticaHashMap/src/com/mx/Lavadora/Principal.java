package com.mx.Lavadora;

import java.util.HashMap;
import java.util.Iterator;
import java.util.Map;
import java.util.Map.Entry;
import java.util.Scanner;
import java.util.Set;

public class Principal {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		int clave; // Sera la KEY del HashMap
		String marca;
		String color;
		double precio;
		int capacidad;

		Lavadora lavadora1 = new Lavadora(1, "Mabe", "Gris", 8499.99, 22);
		Lavadora lavadora2 = new Lavadora(2, "Maverick", "roja", 8000, 25);
		Lavadora lavadora3 = new Lavadora(3, "Wirlpool", "Negra", 23000.99, 23);
		Lavadora lavadora4 = new Lavadora(4, "Koblenz", "blanca", 5600, 30);
		Lavadora lavadora5 = new Lavadora(5, "Midea", "gris", 4000, 25);
		Lavadora lavadora6 = new Lavadora(6, "Mabe", "Gris", 8499.99, 22);
		
		// Auxiliar
		Lavadora lavadora = null;
		
		// Instancia de Implementacion
		Implementacion imp = new Implementacion();
		
		// GUARDAR
		imp.guardar(lavadora1);
		imp.guardar(lavadora2);
		imp.guardar(lavadora3);
		imp.guardar(lavadora4);
		imp.guardar(lavadora5);
		imp.guardar(lavadora6);
		
		// MOSTRAR
		imp.mostrar();
		
		// BUSCAR
		lavadora = new Lavadora(2); // Inicializamos el objeto con valor valido para la CLAVE
		lavadora = imp.buscar(lavadora); // Obtenemos el Valor de la Clave ingresada.
		System.out.println("Valor encontrado:\n" + lavadora);
		
		// EDITAR
		lavadora = new Lavadora(5); // Inicializamos el objeto con valor valido para la CLAVE
		lavadora = imp.buscar(lavadora); // Obtenemos el Valor de la Clave ingresada.
		lavadora.setCapacidad(26); // Editamos informacion
		lavadora.setColor("Blanco");
		imp.editar(lavadora);
		imp.mostrar();
		
		// ELIMINAR
		lavadora = new Lavadora(1); // Inicializamos el objeto con valor valido para la CLAVE
		lavadora = imp.buscar(lavadora); // Obtenemos el Valor de la Clave ingresada.
		imp.eliminar(lavadora);
		System.out.println("\nElemento eliminado:\n" + lavadora + "\nHashMap Actualizado:\n");
		imp.mostrar();
		
		
		// CONTAR
		imp.contar();
		/*
				// 			Inicia MENU
		
		int menuP=0, menuE=0;
		Scanner scan = null;
		
		do {
			System.out.println("-----Menu principal-----"
					+ "\n     1.- ALTA"
					+ "\n     2.- EDITAR (COLOR Y PRECIO)"
					+ "\n     3.- ELIMINAR"
					+ "\n     4.- CONTAR"
					+ "\n     5.- BUSCAR POR CLAVE"
					+ "\n     6.- MOSTRAR"
					+ "\n     7.- SALIR"
					+ "\n     8.- ELiminar por Marca"
					+ "\n     9.- BUSCAR POR Marca"
					+ "\nSeleccione una opcion:");
			
			scan = new Scanner(System.in);
			menuP = scan.nextInt();
			
			switch(menuP) {
			case 1: //alta
				System.out.println("OPCION PARA DAR DE ALTA");
				System.out.print("Escribe la siguiente info:"
						+ "\nClave:");
				scan= new Scanner(System.in);
				clave = scan.nextInt();
				
				System.out.print("Marca:");
				scan= new Scanner(System.in);
				marca = scan.nextLine();
				
				System.out.print("Color:");
				scan= new Scanner(System.in);
				color = scan.nextLine();
				
				System.out.print("Precio:");
				scan= new Scanner(System.in);
				precio = scan.nextDouble();
				
				System.out.print("Capacidad:");
				scan= new Scanner(System.in);
				capacidad = scan.nextInt();
				
				lavadora = new Lavadora(clave, marca, color, precio, capacidad);
				imp.guardar(lavadora);
				System.out.println("Se guardo exitosamente.");
				break;
			case 2: //editar
				break;
			case 3: // eliminar
				System.out.println("OPCION PARA ELIMINAR");
				System.out.println("¿Que clave deseas eliminar?");
				scan= new Scanner(System.in);
				clave = scan.nextInt();
				
				lavadora = new Lavadora(clave);
				lavadora = imp.buscar(lavadora);
				imp.eliminar(lavadora);
				System.out.println("Se elimino correctamente la Lavadora: " + lavadora.getMarca());
				break;
			case 4: // Contar
				System.out.println("OPCION PARA CONTAR");
				imp.contar();
				break;
			case 5: // BuscarXClave
				System.out.println("OPCION PARA BUSCAR");
				imprimirDatosHashMap(imp);
				
				System.out.println("¿Cuál clave deseas buscar?");
				scan = new Scanner(System.in);
				clave = scan.nextInt();
				
				// Validamos que exista la clave para buscar.
				if(imp.hash.containsKey(clave)) {
					lavadora = new Lavadora(clave);
					lavadora = imp.buscar(lavadora);
					System.out.println("La lavadora encontrada es:\n" + lavadora);
				} else {
					System.out.println("La clave que intenta buscar no existe.\n");
				}
				
				break;
			case 6: // Mostrar
				System.out.println("OPCION PARA MOSTRAR");
				if(!imp.hash.isEmpty()) {
					imp.mostrar();
				} else {
					System.out.println("No existe informacion para mostrar\n");
				}
				break;
			case 7:	// SALIR
				break;
			case 8:
				imprimirDatosHashMap(imp);
				
				System.out.println("¿Cuál marca deseas Eliminar?");
				scan = new Scanner(System.in);
				marca = scan.nextLine();
				
				imp.eliminarPorMarca2(marca);
				
				
				break;
			case 9:
				System.out.println("OPCION PARA BUSCAR POR MARCA");
				imprimirDatosHashMap(imp);
				
				System.out.println("¿Cuál marca deseas buscar?");
				scan = new Scanner(System.in);
				marca = scan.nextLine();
				//HashMap lavadoras = imp.buscarPorMarca(marca);
				//lavadora = imp.buscarPorMarca2(marca);
				//System.out.println("La lavadora encontrada es:\n" + lavadora);
				
				imp.buscarPorMarca3(marca);
				
				break;
			default: // Casi por defecto.
				break;
			}//Switch
		}while(menuP != 7);*/
	} // Main
	
	// Metodo para imprimir las Claves que contiene el HashMap
	public static void imprimirDatosHashMap(Implementacion imp) {
		/*
		// Primera forma de recorrer el hashMap
		System.out.println("PRIMERA FORMA\n");
		Iterator iterador = imp.hash.entrySet().iterator();
		while(iterador.hasNext()) {
			Entry entry = (Entry) iterador.next(); 
			System.out.println("Clave: " + entry.getKey());
		}
		
		// Segunda forma de recorrer el HashMap
		System.out.println("SEGUNDA FORMA\n");*/
		for(Lavadora lavadora : imp.hash.values()) {
			System.out.println("Clave: " + lavadora.getClave() + ", Lavadora " + lavadora.getMarca());
		}
		/*
		// Tercera forma de recorrer el HashMap
		System.out.println("TERCERA FORMA\n");
		for(Entry entry : imp.hash.entrySet()) {
			System.out.println("Clave: " + entry.getKey());
		}
		
		System.out.println("TERCERA FORMA\n");
		for(Entry entry : imp.hash.entrySet()) {
			System.out.println("Value: " + entry.getValue());
		}
		
		// Cuarta forma de recorrer el HashMap
		System.out.println("CUARTA FORMA\n");
		for(int clave : imp.hash.keySet()) {
			System.out.println("Clave: " + clave);
		}*/
		
	} // imprimirDatosHashMap
	
} // Principal



/*
  
"
*Tarea practica:*
-----Menu principal-----"
+ "\n     1.- ALTA"
+ "\n     2.- EDITAR (cualquier atributo)"
+ "\n     3.- ELIMINAR por Clave"
+ "\n     4.- ELIMINAR por otro elemento"
+ "\n     5.- ELIMINAR todo"
+ "\n     6.- CONTAR"
+ "\n     7.- Validar si esta vacio el HASH"
+ "\n     8.- BUSCAR POR CLAVE"
+ "\n     9.- BUSCAR POR otro Atributo"
+ "\n     10.- MOSTRAR"
+ "\n     11.- SALIR"
+ "\nSeleccione una opcion:");

*Tarea de investigacion:*

¿Que es la herencia?
Tipos de herencia
*/










