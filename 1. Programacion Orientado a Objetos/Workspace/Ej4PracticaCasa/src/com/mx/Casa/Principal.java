package com.mx.Casa;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
        // Variables locales
        String color;
        int noPisos;
        double precio;
        String direccion;
        int noHabitaciones;
        
        Casa casa = null;
        
        Implementacion imp = new Implementacion();

        // Agregar datos iniciales
        Casa casa1 = new Casa("Gris", 2, 2500000, "av.SiempreViva", 7);
        Casa casa2 = new Casa("blanca", 2, 700500, "Naucalpan", 5);
        Casa casa3 = new Casa("beige", 2, 1700000, "El Roble", 4);
        Casa casa4 = new Casa("Blanca", 2, 1200000, "Calle 5 de Mayo 15", 8);
        Casa casa5 = new Casa("Naranja", 3, 100000, "Constituyentes no.125", 7);
        imp.guardar(casa1);
        imp.guardar(casa2);
        imp.guardar(casa3);
        imp.guardar(casa4);
        imp.guardar(casa5);

        Scanner scan = new Scanner(System.in);
        int menuP = 0, menuS = 0, indice = 0;
        do {
            System.out.println("MENU DEL CRUD DE CASAS" + "\n 1.- Alta" + "\n 2.- Editar" + "\n 3.- Mostrar" + "\n 4.- Eliminar" + "\n 5.- Buscar" + "\n 6.- Contar" + "\n 7.- Salir" + "\nSeleccione una opcion:");
            try {
                menuP = scan.nextInt();
                scan.nextLine();
                switch (menuP) {
                    case 1:
                        System.out.println("*** Opcion para agregar una nueva casa ***");
                        System.out.println("Ingresa el color");
                        color = scan.nextLine();
                        System.out.println("Ingresa el numero de pisos");
                        noPisos = scan.nextInt();
                        scan.nextLine();
                        System.out.println("Ingresa el precio");
                        precio = scan.nextDouble();
                        scan.nextLine();
                        System.out.println("Ingresa la direccion");
                        direccion = scan.nextLine();
                        System.out.println("Ingresa el numero de habitaciones");
                        noHabitaciones = scan.nextInt();
                        scan.nextLine();
                        casa = new Casa(color, noPisos, precio, direccion, noHabitaciones);
                        imp.guardar(casa);
                        System.out.println("\nRegistro guardado correctamente\n");
                        break;
                    case 2:
                        System.out.println("*** Opcion para editar una casa ***");
                        imprimirDatos(imp);
                        if (imp.lista.size() > 0) {
                            System.out.println("Indica el indice para mostrar la informacion");
                            indice = scan.nextInt();
                            scan.nextLine();
                            if (indice >= 0 && indice < imp.lista.size()) {
                                casa = imp.buscar(indice);
                                do {
                                    System.out.println("**** M E N U E D I T A R ****");
                                    System.out.println("1.- COLOR");
                                    System.out.println("2.- NUMERO DE PISOS");
                                    System.out.println("3.- PRECIO");
                                    System.out.println("4.- DIRECCION");
                                    System.out.println("5.- NUMERO DE HABITACIONES");
                                    System.out.println("6.- SALIR");
                                    System.out.println("*** Elige una opcion ***");
                                    menuS = scan.nextInt();
                                    scan.nextLine();
                                    switch (menuS) {
                                        case 1:
                                            System.out.println("Ingresa el nuevo color");
                                            color = scan.nextLine();
                                            casa.setColor(color);
                                            break;
                                        case 2:
                                            System.out.println("Ingresa el nuevo numero de pisos");
                                            noPisos = scan.nextInt();
                                            scan.nextLine();
                                            casa.setNoPisos(noPisos);
                                            break;
                                        case 3:
                                            System.out.println("Ingresa el nuevo precio");
                                            precio = scan.nextDouble();
                                            scan.nextLine();
                                            casa.setPrecio(precio);
                                            break;
                                        case 4:
                                            System.out.println("Ingresa la nueva direccion");
                                            direccion = scan.nextLine();
                                            casa.setDireccion(direccion);
                                            break;
                                        case 5:
                                            System.out.println("Ingresa el nuevo numero de habitaciones");
                                            noHabitaciones = scan.nextInt();
                                            scan.nextLine();
                                            casa.setNoHabitaciones(noHabitaciones);
                                            break;
                                        case 6:
                                            System.out.println("Regresando al menu principal...");
                                            break;
                                        default:
                                            System.out.println("Opcion invalida");
                                            break;
                                    }
                                } while (menuS != 6);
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
                        System.out.println(" *Opcionamiento para eliminar un registro");
                        imprimirDatos(imp);
                        if (imp.lista.size() > 0) {
                            System.out.println("Indica el indice que deseas eliminar");
                            indice = scan.nextInt();
                            if (indice >= 0 && indice < imp.lista.size()) {
                                imp.eliminar(indice);
                                System.out.println("Eliminacion exitosa");
                            } else {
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
                                casa = imp.buscar(indice);
                                System.out.println("Esta es la informacion de la casa");
                                System.out.println(casa);
                            } else {
                                System.out.println("indice no valido");
                            }
                        }
                        break;
                    case 6:
                        System.out.println("OPCION PARA CONTAR LA CANTIDAD DE ELEMENTOS");
                        imp.contarRegistros();
                        break;
                    case 7 :
                    	System.out.println("hasta pronto");
                    	break;
                    default:
                        System.out.println("Opcion Invalida");
                        break;
                }
            } catch (InputMismatchException e) {
                System.out.println("Entrada invalida, porfavor ingresa un numero");
                scan.nextLine();
            } catch (Exception e) {
                System.err.println("Ocurrio un error inesperado");
            }
        } while (menuP != 7);
        scan.close();
    }

    public static void imprimirDatos(Implementacion imp) {
        System.out.println("**** CASAS REGISTRADAS ****");
        if (imp.lista.size() > 0) {
            for (int i = 0; i < imp.lista.size(); i++) {
                System.out.println("La casa [" + i + "] de color: " + imp.lista.get(i).getColor());
            }
        } else {
            System.err.println("NO HAY REGISTROS DISPONIBLES");
        }
    }
}