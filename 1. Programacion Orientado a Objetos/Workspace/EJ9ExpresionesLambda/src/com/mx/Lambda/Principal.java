package com.mx.Lambda;

import java.util.ArrayList;
import java.util.List;
import java.util.OptionalDouble;
import java.util.stream.Collectors;

public class Principal {

	public static void main(String [] args) {
		
		List<Alumno> lista = new ArrayList<Alumno>();

		lista.add(new Alumno(1020, "Juan", "Sanchez", "Olivares", 25, "Ing. En Sistemas Computacionales", "BUAP"));
		lista.add(new Alumno(1021, "Jorge", "Alacantara", "Borguez", 21, "FIQ", "BUAP"));
		lista.add(new Alumno(1022, "Mario", "Fernandez", "Ozuna", 24, "Quimica", "BUAP"));
		lista.add(new Alumno(1023, "Brenda", "Britani", "Yandel", 26, "FCC", "BUAP"));
		lista.add(new Alumno(1024, "Angel", "Ribas", "Olvera", 23, "Ingenieria en Ciencias de la Computacion", "UTP"));
		lista.add(new Alumno(1025, "Raul", "Lopez", "Lopez", 24, "Lic. en Ciencias de la Computacion", "ITP"));
		lista.add(new Alumno(1026, "Karla", "Martinez", "Perez", 26, "Ingenieria en Ciencias de la Computacion","BUAP"));
		lista.add(new Alumno(1027, "Martin", "Olguin", "Olguin", 27, "Lic. Derecho", "CESNe"));
		lista.add(new Alumno(1028, "Sabrina", "Rosales", "Hernandez", 25, "Lic. Administracón", "UAEM"));
		lista.add(new Alumno(1029, "Edgar", "Quinto", "De Jesus", 23, "Lic. Administración", "UAEM"));
		lista.add(new Alumno(1030, "Sara", "Miranda", "Hernandez", 22, "Lic. Administracion", "UPAEP"));
		lista.add(new Alumno(1031, "Aline", "Flores", "Ruiz", 20, "Medicina Veterinaria", "BUAP"));
		lista.add(new Alumno(1032, "Donovan", "Vazquez", "Lopez", 23, "Lic. Fisico Matematicas", "UVM"));
		lista.add(new Alumno(1033, "Ana", "Martinez", "Gonzalez", 22, "Lic. Medicina", "UNAM"));
		lista.add(new Alumno(1034, "Carlos", "Pereyra", "Lopez", 23, "Lic. Medicina", "ITESM"));
		lista.add(new Alumno(1035, "Lucia", "Cota", "Sierra", 21, "Lic. Medicina", "UAM"));
	 
		//System.out.println(lista);
	
		
		

		// Aplicación de la Expresión LAMNDA
		lista.forEach(
				// Expresión LAMBDA

				(alumno) -> {
					System.out.println("Nombre del alumno: " 
											+ alumno.getNombre() + " " 
											+ alumno.getaPaterno()
											+ alumno.getaMaterno());
				}

		);

		// --------------------------------------------------------------------------------------------

		System.out.println("\n\n---------------> Detalle del alumno:\n\n");
		
		// imprimir la inforamacion del Alumno aplicando filtros.
		lista.stream().filter(
				// Expresion Lambda
				arg -> 
				arg.getUniversidad().equalsIgnoreCase("Buap"))
		.forEach(
				// Expresion Lambda
				alumno -> 
				System.out.println("Nombre: " 	+ alumno.getNombre() 
								+ ", Carrera: " + alumno.getCarrera()
								+ ", Universidad: " + alumno.getUniversidad()));

		// --------------------------------------------------------------------------------------------
		// Expresion Lambda con Interface Funcional

		/*Saludo mensaje = (saludo) -> {
			return saludo;
		};

		System.out
				.println("\n Expreciones LAMBDA con 1 parametro\n" + mensaje.saludar("Mensaje con Expresiones LAMBDA"));
*/
		Saludo mensaje = (saludo,despedida) -> saludo + " y " + despedida;
		
		System.out.println("\n Expreciones LAMBDA con 2 parametros\n\n" + mensaje.saludar("Hola", "Hasta luego"));
		
		
		 // Filtrar alumnos con edad mayor a 22
        List<Alumno> mayoresDe22 = lista.stream()
                .filter(alumno -> alumno.getEdad() > 22)
                .collect(Collectors.toList()); 
        System.out.println("Alumnos mayores a 22 años: " + mayoresDe22);

        // Filtrar alumnos cuyo nombre termine en 'S'
        List<Alumno> nombresTerminanEnS = lista.stream()
                .filter(alumno -> alumno.getNombre().endsWith("s"))
                .collect(Collectors.toList());
        System.out.println("Alumnos cuyo nombre termina en 'S': " + nombresTerminanEnS);

        // Ordenar alumnos por su nombre (orden ascendente)
        List<Alumno> ordenadosPorNombre = lista.stream()
                .sorted((a1, a2) -> a1.getNombre().compareTo(a2.getNombre()))
                .collect(Collectors.toList());
        System.out.println("Alumnos ordenados por nombre: " + ordenadosPorNombre);

        // Contar alumnos de la carrera de Lic. Medicina
        long contadorLicMedicina = lista.stream()
                .filter(alumno -> alumno.getCarrera().equals("Lic. Medicina"))
                .count();
        System.out.println("Cantidad de alumnos en Lic. Medicina: " + contadorLicMedicina);

        // Mapear los nombres de los alumnos a mayúsculas
        List<String> nombresEnMayusculas = lista.stream()
                .map(alumno -> alumno.getNombre().toUpperCase())
                .collect(Collectors.toList());
        System.out.println("Nombres en mayúsculas: " + nombresEnMayusculas);

        // Calcular el promedio de las edades de todos los alumnos
        OptionalDouble promedioEdades = lista.stream()
                .mapToInt(Alumno::getEdad)
                .average();
        System.out.println("Promedio de las edades: " + (promedioEdades.isPresent() ? promedioEdades.getAsDouble() : 0.0));
		
        
        System.out.println("\n\n\n\n"); 
     // Filtrar alumnos con edad mayor a 22
        
        List<Alumno> mayorDe22 = lista.stream()
                .filter(alumno -> alumno.getEdad() > 22) // Filtra aquellos alumnos cuya edad es mayor a 22
                .collect(Collectors.toList()); // Recoge los resultados filtrados en una nueva lista
        System.out.println("Alumnos mayores a 22 años: " + mayoresDe22); // Imprime la lista filtrada

        // Filtrar alumnos cuyo nombre termine en 'S'
        List<Alumno> nombreTerminanEnS = lista.stream()
                .filter(alumno -> alumno.getNombre().endsWith("s")) // Filtra alumnos cuyo nombre termina en 'S'
                .collect(Collectors.toList()); // Recoge los resultados filtrados en una nueva lista
        System.out.println("Alumnos cuyo nombre termina en 'S': " + nombresTerminanEnS); // Imprime la lista filtrada

        // Ordenar alumnos por su nombre (orden ascendente)
        List<Alumno> ordenadoPorNombre = lista.stream()
                .sorted((a1, a2) -> a1.getNombre().compareTo(a2.getNombre())) // Ordena los alumnos por nombre
                .collect(Collectors.toList()); // Recoge los resultados ordenados en una nueva lista
        System.out.println("Alumnos ordenados por nombre: " + ordenadosPorNombre); // Imprime la lista ordenada

        // Contar alumnos de la carrera de Lic. Medicina
        long contLicMedicina = lista.stream()
                .filter(alumno -> alumno.getCarrera().equals("Lic. Medicina")) // Filtra los alumnos de Lic. Medicina
                .count(); // Cuenta cuántos alumnos pasan el filtro
        System.out.println("Cantidad de alumnos en Lic. Medicina: " + contadorLicMedicina); // Imprime el conteo

        // Mapear los nombres de los alumnos a mayúsculas
        List<String> nombreEnMayusculas = lista.stream()
                .map(alumno -> alumno.getNombre().toUpperCase()) // Convierte el nombre de cada alumno a mayúsculas
                .collect(Collectors.toList()); // Recoge los nombres en una nueva lista
        System.out.println("Nombres en mayúsculas: " + nombresEnMayusculas); // Imprime la lista de nombres en mayúsculas

        // Calcular el promedio de las edades de todos los alumnos
        OptionalDouble promedioEdad = lista.stream()
                .mapToInt(Alumno::getEdad) // Convierte el flujo de alumnos en un flujo de edades
                .average(); // Calcula el promedio de las edades
        System.out.println("Promedio de las edades: " + (promedioEdades.isPresent() ? promedioEdades.getAsDouble() : 0.0)); // Imprime el promedio

        
        
 
    
        CalcularPromedio averageCalculator = alumnos -> {
            OptionalDouble average = alumnos.stream()
                    .mapToInt(Alumno::getEdad)
                    .average(); 
            return average.isPresent() ? average.getAsDouble() : 0.0;
        };

        double averageAge = averageCalculator.calculateAverage(lista);
        System.out.println("Promedio de las edades: " + averageAge);
        
	}  
}
