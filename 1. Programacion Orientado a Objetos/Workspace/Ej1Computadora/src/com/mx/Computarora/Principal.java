package com.mx.Computarora;

import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

public class Principal {

	@SuppressWarnings("resource")
	public static void main(String[] args) {
		
		// Instancia del objeto Computadora
		
		Computadora compu1 = new Computadora("Dell", "Inspiron", 12000.50, 8, "256gb");
		Computadora warMachine = new Computadora("Azuz", "Lentium", 24000.00, 16, "1TB");
		Computadora compu = new Computadora("Dell", "Alienware X17", 35000, 64, "4 TB");
		Computadora equipo1 = new Computadora("DEll", "inspiron", 12000.50, 8, "256gb");
		Computadora com2 = new Computadora("HP", "Pavilion", 13500.99, 16, "512GB");
		Computadora pc = new Computadora("Lenovo", "X1 carbon", 5700.00, 8, "200gb SSD");
		Computadora equipoDos = new Computadora("HP", "Inspirion", 15000.01, 9, "480gb");
		
		// Instancia no inicializada
		
				Computadora auxComp = null;
				
		// Asignacion de instancia de objetos a una lista
				
		List<Computadora> listaComputadoras = new ArrayList<Computadora>();

		// agregacion de los objetos a la lista creada

		listaComputadoras.add(equipoDos);
		listaComputadoras.add(equipo1);
		listaComputadoras.add(warMachine);
		listaComputadoras.add(pc);
		listaComputadoras.add(com2);
		listaComputadoras.add(compu);
		listaComputadoras.add(compu1);
		/*
		 * / //Instancia no inicializada Computadora auxComp = null;
		 */

		/*
		 * //Mostrar los elementos de la lista System.out.println(listaComputadoras);
		 * 
		 * 
		 * // Buscar un elemento de la lista ocupando una instancia auxiliar
		 * 
		 * //Instancia no inicializada Computadora auxComp = null;
		 * 
		 * auxComp = listaComputadoras.get(0);
		 * 
		 * System.out.println(auxComp);
		 * 
		 * 
		 * //Editar auxComp = listaComputadoras.get(0); auxComp.setMarca("ASUS");
		 * 
		 * System.out.println(auxComp);
		 * 
		 * System.out.println(listaComputadoras);
		 * 
		 * auxComp = listaComputadoras.remove(0); System.err.println(auxComp);
		 * 
		 * 
		 * System.out.println(listaComputadoras);
		 * 
		 * 
		 * //contar los elementos de una lista System.out.println("Hay [" +
		 * listaComputadoras.size()+"] elementos en la lista de computadoras");
		 * 
		 * //eliminar todos los elementos de la lista
		 * 
		 * listaComputadoras.clear();
		 * 
		 * 
		 * //Validar si la lista esta vacia con una condicion if
		 * (listaComputadoras.isEmpty()) { System.out.println("LISTA VACIA"); } else {
		 * System.out.println(listaComputadoras); }
		 * 
		 * //Validar si la lista esta vacia con un operador ternario
		 * System.out.println(listaComputadoras.isEmpty() ? "lista vacia" :
		 * listaComputadoras);
		 */
//Declaracion de variables locales
		
		String marca;
		String modelo;
		double precio;
		int ram;
		String capacidad;

		Scanner scan = null;
		
		int menuP = 0, menuE = 0, indice = 0;

		// inicia el menu Gestion de Computadoras con un ciclo "DO" hacer
		do {

			System.out.println("** BIENVENIDO AL GESTOR DE COMPUTADORAS**\n");
			System.out.println("--------- M E N U  P R I N C I P A L ---------\n");

			System.out.println("1.- AGREGAR ");
			System.out.println("2.- MOSTRAR ");
			System.out.println("3.- EDITAR ");
			System.out.println("4.- BUSCAR ");
			System.out.println("5.- ELIMINAR");
			System.out.println("6.- CONTAR ");
			System.out.println("7.- SALIR");

			System.out.println("\n¡SELECCIONA UNA OPCION!\n");

			scan = new Scanner(System.in);

			menuP = scan.nextInt();

			switch (menuP) {

			case 1:// ALTA DE UN NUEVO REGISTRO DE COMPUTADORA
				System.out.println("\n*OPCION PARA DAR DE ALTA UN REGSISTRO*\n");

				System.out.println("ESCRIBE LA MARCA DE LA COMPUTADORA");
				scan = new Scanner(System.in);
				marca = scan.nextLine();

				System.out.println("ESCRIBE EL MODELO DE LA COMPUTADORA");
				scan = new Scanner(System.in);
				modelo = scan.nextLine();

				System.out.println("ESCRIBE EL PRECIO DE LA COMPUTADORA");
				scan = new Scanner(System.in);
				precio = scan.nextDouble();

				System.out.println("ESCRIBE LA RAM DE LA COMPUTADORA");
				scan = new Scanner(System.in);
				ram = scan.nextInt();

				System.out.println("ESCRIBE LA CAPACIDAD DE LA COMPUTADORA");
				scan = new Scanner(System.in);
				capacidad = scan.nextLine();

				Computadora nuevaComputadora = new Computadora(marca, modelo, precio, ram, capacidad);

				 // Validación que utiliza un operador ternario
			    boolean existe = listaComputadoras.stream()
			        .anyMatch(computadora -> computadora.equals(nuevaComputadora));

			    String resultado = !existe ? (listaComputadoras.add(nuevaComputadora) ?  "Computadora [" + nuevaComputadora.getMarca() + "] agregada exitosamente\n" 
			            : "Error al agregar la computadora.") :  "Esta computadora ya existe en la lista. No se puede agregar.";

			    System.out.println(resultado);
				
				//listaComputadoras.add(auxComp);

				//System.out.println("Computadora [" + auxComp.getMarca() + "] agregada exitosamente\n");

				break;

			case 2:

				System.out.println("OPCION PARA MOSTRAR LAS COMPUTADORAS");
				System.out.println("\nLa informacion almacenada es la siguiente:\n" + listaComputadoras);

				break;
				
			case 3:

				System.out.println("*OPCION PARA EDITAR LOS DATOS DE UNA COMPUTADORA *");

				for (int i = 0; i < listaComputadoras.size(); i++)

					System.out.println("INDICE [" + i + "] | MARCA: " + listaComputadoras.get(i).getMarca());

				System.out.println("\nESCRIBE EL INIDICE DE LA COMPUTADORA A EDITAR\n");

				scan = new Scanner(System.in);

				indice = scan.nextInt();

				if (indice < 0 || indice >= listaComputadoras.size()) {
					System.err.println("El registro no se encuentra en la lista \n");
				} else {
					auxComp = listaComputadoras.get(indice);
					do {
						System.out.println("Opción para editar una computadora.\n");
						System.out.println("1.- EDITAR MARCA");
						System.out.println("2.- EDITAR MODELO");
						System.out.println("3.- EDITAR PRECIO");
						System.out.println("4.- EDITAR RAM");
						System.out.println("5.- EDITAR CAPACIDAD");
						System.out.println("6.- REGRESAR AL MENU ANTERIOR");
						System.out.println("\nSelecione una opción:");

						scan = new Scanner(System.in);
						menuE = scan.nextInt();

						switch (menuE) {
						case 1: // Editar Marca
							System.out.println("Introduce la nueva Marca:");
							scan = new Scanner(System.in);
							marca = scan.nextLine();
							auxComp.setMarca(marca);
							listaComputadoras.set(indice, auxComp);
							
							System.out.println("Marca actualizada\n");
							System.out.println(auxComp);

							break;
						case 2: 
							// Editar Modelo
							System.out.println("Introduce el nuevo Modelo:");
							scan = new Scanner(System.in);
							modelo = scan.nextLine();
							auxComp.setModelo(modelo);
							listaComputadoras.set(indice, auxComp);
							
							System.out.println("Modelo actualizado\n");
							System.out.println(auxComp);
							
							break;
				
						case 3://Editar precio
							System.out.println("Introduce el nuevo Precio");
							scan = new Scanner(System.in);
							precio = scan.nextDouble();
							auxComp.setPrecio(precio);
							listaComputadoras.set(indice, auxComp);
							
							System.out.println("Precio actualizado:\n");
							System.out.println(auxComp);
							
							break;
						case 4:
							// Editar RAM
							System.out.println("Introduce la nueva RAM:");
							scan = new Scanner(System.in);
							ram = scan.nextInt();
							auxComp.setRam(ram);
							listaComputadoras.set(indice, auxComp);
							
							System.out.println("RAM actualizada a: " + ram + "GB");
							System.out.println(auxComp);
							
							break;
							
						case 5:// Editar Capacidad
							System.out.println("Introduce la nueva Capacidad");
							scan = new Scanner(System.in);
							capacidad = scan.nextLine();
							auxComp.setCapacidad(capacidad);
							listaComputadoras.set(indice, auxComp);
							
							System.out.println("Capacidad actualizada\n");
							System.out.println(auxComp);
							
							break;
						case 6:
							System.out.println("Regresando al menú anterior...");
							break;							
						default:
							System.out.println("Opción no válida. Intenta de nuevo.");
							break;
						}

					} while (menuE > 3);

				}

				break;
				
			case 4: //BUSCAR
				String indMarca;
				System.out.println("*OPCION PARA BUSCAR LOS DATOS DE UNA COMPUTADORA POR MARCA *");

				for (int i = 0; i < listaComputadoras.size(); i++)

					System.out.println("INDICE [" + i + "] | MARCA: " + listaComputadoras.get(i).getMarca());

				System.out.println("\nESCRIBE LA MARCA DE LA COMPUTADORA A BUSCAR\n");

				scan = new Scanner(System.in);

				indice = scan.nextInt();

				if (indice < 0 || indice >= listaComputadoras.size()) {
					System.err.println("El registro no se encuentra en la lista \n");
				} else {
					auxComp = listaComputadoras.get(indice);
					System.out.println("Elemento encontrado");
					System.out.println(auxComp); 
				}
				break;
				
			case 5: //Eliminar
				System.out.println("*OPCION PARA ELIMINAR EL REGISTRO DE UNA COMPUTADORA*");

				for (int i = 0; i < listaComputadoras.size(); i++)

					System.out.println("INDICE [" + i + "] | MARCA: " + listaComputadoras.get(i).getMarca());

				System.out.println("\nESCRIBE EL INDICE DE LA COMPUTADORA A ELIMINAR\n");

				scan = new Scanner(System.in);

				indice = scan.nextInt();

				if (indice < 0 || indice >= listaComputadoras.size()) {
					System.err.println("El registro no se encuentra en la lista \n");
				} else {
					auxComp = listaComputadoras.get(indice);
					
					listaComputadoras.remove(indice);
					
					System.out.println("Elemento Eliminado");
					System.out.println(auxComp); 
				}
				break;
				
			case 6://Contar
				System.out.println("OPCION PARA CONTAR LOS ELEMENTOS DE LA LISTA\n");
				System.out.println("El numero total de computadoras es: " + listaComputadoras.size()+"\n\n\n\n\n");
				break;
				
			case 7: //Salir
				System.out.println("HASTA PRONTO");
				break;

			default:
				System.out.println("Opcion invalida, intente de nuevo");
				break;
			}

		} while (menuP != 7); // while (menuP > 7);
	}
}
