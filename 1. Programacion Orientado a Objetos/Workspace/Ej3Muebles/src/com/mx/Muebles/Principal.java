package com.mx.Muebles;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {

	public static void main(String[] args) {
		// Variables locales

		String color;
		double precio;
		int noPiezas;
		String material;
		String ubicacion;

		Mueble m1 = new Mueble("Gris", 8000.78, 5, "tela", "sala");
		Mueble m2 = new Mueble("Terracota", 2000, 2, "caoba", "sala");
		Mueble sofa = new Mueble("azul", 12000.50, 8, "cuero", "sala");
		Mueble m3 = new Mueble("cafe", 6999.99, 2, "madera", "comedor");
		Mueble miMueble = new Mueble("Verde", 5000.00, 1, "tela", "sala");

		Mueble mueble = null;

		Implementacion imp = new Implementacion();

		imp.guardar(m1);
		imp.guardar(m2);
		imp.guardar(sofa);
		imp.guardar(m3);
		imp.guardar(miMueble);

		/*
		 * imp.mostrar();
		 * 
		 * mueble = imp.buscar(2); mueble.setMaterial("vinipiel");
		 * 
		 * System.out.println(mueble);
		 * 
		 * mueble = imp.buscar(2); imp.eliminar(mueble);
		 * 
		 * imp.mostrar();
		 * 
		 * imp.contarRegistros();
		 */
		Scanner scan = new Scanner(System.in);

		int menuP = 0, menuS = 0, indice = 0;
		
		do {
			System.out.println("MENU DEL CRUD DE MUEBLES" 
					+ "\n     1.- Alta" 
					+ "\n     2.- Editar"
					+ "\n     3.- Mostrar" 
					+ "\n     4.- Eliminar" 
					+ "\n     5.- Buscar" 
					+ "\n     6.- Contar"
					+ "\n     7.- Salir" 
					+ "\nSeleccione una opcion:");
			// Declaracion del blque try-catch para el manejo de errores
			// El usuario solo puede ingresar numeros
			try {
				
				menuP = scan.nextInt();
				
				scan.nextLine();

				switch (menuP) {
				
				case 1:
					System.out.println("*** Opcion para agregar un nuevo registro ***");

					System.out.println("Ingresa el color");
					color = scan.nextLine();

					System.out.println("Ingresa el precio");
					precio = scan.nextDouble();
					scan.nextLine();

					System.out.println("Ingresa el numero de piezas");
					noPiezas = scan.nextInt();
					scan.nextLine();

					System.out.println("Ingresa el Material");
					material = scan.nextLine();

					System.out.println("Ingresa la ubicacion");
					ubicacion = scan.nextLine();

					mueble = new Mueble(color, precio, noPiezas, material, ubicacion);

					imp.guardar(mueble);

					System.out.println("\nRegistro guardado correctamente\n");

					break;

				case 2:
					System.out.println("*** Opcion para editar un registro ***");
					
					imprimirDatos(imp);

					if (imp.lista.size() > 0) {

						System.out.println("Indica el indice para mostrar la informacion");

						indice = scan.nextInt();

						scan.nextLine();

						if (indice > 0 && indice < imp.lista.size()) {

							mueble = imp.buscar(indice);

							do {
								System.out.println("**** M E N U  E D I T A R ****");
								System.out.println("1.- COLOR");
								System.out.println("2.- MATERIAL");
								System.out.println("3.- PRECIO");
								System.out.println("4.- NUMERO DE PIEZAS");
								System.out.println("5.- UBICACION");
								System.out.println("6.- SALIR");
								System.out.println("*** Elige una opcion ***");

								menuS = scan.nextInt();
								
								scan.nextLine();

								switch (menuS) {
								
								case 1:

									System.out.println("Ingresa el nuevo color");
									
									color = scan.nextLine();
									
									mueble.setColor(color);
									
									break;
									
								case 2:
									
									System.out.println("Ingresa el nuevo Material");
									
									material = scan.nextLine();
									
									mueble.setColor(material);
									
									break;
									
								case 3:
									
									System.out.println("Ingresa el nuevo Precio");
									
									precio = scan.nextDouble();
									
									mueble.setPrecio(precio);
									
									break;
									
								case 4:
									
									System.out.println("Ingresa el nuevo Numero de Piezas");
									
									noPiezas = scan.nextInt();
									
									mueble.setNoPiezas(noPiezas);
								
									break;
									
								case 5 :
									
									System.out.println("Ingresa la nueva ubicacion");
									
									ubicacion = scan.nextLine();
									
									mueble.setColor(ubicacion);
									
									break;
									
								case 6:
									
									System.out.println("Regresando al menu principal...");
									
								break;
								
								default:
									
									System.out.println("Opcion invalida");
									
									break;
								}

							} while (menuS > 6);
							
						} else {
							
							System.out.println("Indice fuera de rango");
							
						}
						
					}
					
					break;

				case 3:
					
					System.out.println("*** Opcion para mostrar registros ***");
					
					if (imp.lista.size() > 0) {
						
						imp.mostrar();
						
					} else {
						
						System.err.println("no hay registros disponibles");
						
					}
					break;
						
				case 4:
					
					System.out.println(" **Opcion para eliminar un registro***");
					
					imprimirDatos(imp);
					
					if (imp.lista.size() > 0 ) {
						
						System.out.println("Indica el indice que deseas eliminar");
						
						indice  =  scan.nextInt();
						
						if (indice >= 0 && indice < imp.lista.size()) {
							
							imp.eliminar(indice);
							
							System.out.println("Eliminacion exitosa");
							
						}else {
							
							System.out.println("Indice fuera de rango");
							
						}
					}
					break;
					
				case 5:
					
					System.out.println("Opcion para buscar");
					
					imprimirDatos(imp);
					
					if (imp.lista.size() > 0) {
						
						System.out.println("indica el indice para mostrar informacion");
						
						indice = scan.nextInt();
						
						if (indice >= 0 && indice < imp.lista.size()) {
							
							mueble = imp.buscar(indice);
							
							System.out.println("Esta es la informacion del mueble");
							
							System.out.println(mueble);
							
						}else {
							
							System.out.println("indice no valido");
						}
					}	
					
					break;
					
				case 6:
					
					System.out.println("OPCION PARA CONTAR LA CANTIDAD DE ELEMENTOS");
					
					imp.contarRegistros();
					
					break;
					
				default:
					System.out.println("Opcion Invalida");
					break;
				}
				
			}catch(InputMismatchException e) {
				
				System.out.println("Entrada invalida, porfavor ingresa un numero");
			
				scan.nextLine();
				
			} catch (Exception e) {

				System.err.println("Ocurrio un error inesperado");
				
			}

		} while (menuP < 7);
		
		scan.close();
	}

	public static void imprimirDatos(Implementacion imp) {
		
		System.out.println("**** MUEBLES REGISTRADOS ****");
		
		if (imp.lista.size() > 0) {
			
			for (int i = 0; i < imp.lista.size(); i++) {
				
				System.out.println("El mueble [" + i + "] de color: " + imp.lista.get(i).getColor());
				
			}
			
		} else {
			
			System.err.println("NO HAY REGISTROS DISPONIBLES");
			
		}

	}

}
