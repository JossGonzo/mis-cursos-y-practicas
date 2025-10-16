package com.mx.Persona;

import java.util.Scanner;

public class Principal {
    public static void main(String[] args) {
    	
        Scanner scanner = new Scanner(System.in);
        
        // Primer objeto: pide datos por teclado
        System.out.println("Introduce el nombre:");
        String nombre = scanner.nextLine();
        
        System.out.println("Introduce la edad:");
        int edad = Integer.parseInt(scanner.nextLine());
        
        System.out.println("Introduce el sexo (H/M):");
        char sexo = scanner.nextLine().charAt(0);
        
        System.out.println("Introduce el peso (kg):");
        double peso = Double.parseDouble(scanner.nextLine());
        
        System.out.println("Introduce la altura (cm):");
        double altura = Double.parseDouble(scanner.nextLine());

        Persona persona1 = new Persona(nombre, edad, sexo, peso, altura);

        // Segundo objeto: pide datos menos peso y altura
        System.out.println("Introduce el nombre para la segunda persona:");
        String nombre2 = scanner.nextLine();
        
        System.out.println("Introduce la edad para la segunda persona:");
        int edad2 = Integer.parseInt(scanner.nextLine());
        
        System.out.println("Introduce el sexo para la segunda persona (H/M):");
        char sexo2 = scanner.nextLine().charAt(0);

        Persona persona2 = new Persona(nombre2, edad2, sexo2);

        // Tercer objeto: constructor por defecto
        Persona persona3 = new Persona();
        
        // Usando métodos set para asignar valores
        persona3.setNombre("Persona3");
        persona3.setEdad(30);
        persona3.setSexo('H');
        persona3.setPeso(75);
        persona3.setAltura(175);

        // Mostrando resultados
        mostrarResultados(persona1);
        mostrarResultados(persona2);
        mostrarResultados(persona3);

        scanner.close();
    }

    private static void mostrarResultados(Persona persona) {
    	
        // Comprobar IMC
        int imcResultado = persona.calcularIMC();
        
        String imcMensaje;
        
        switch (imcResultado) {
            case -1:
                imcMensaje = "por debajo de su peso ideal.";
                break;
            case 0:
                imcMensaje = "en su peso ideal.";
                break;
            case 1:
                imcMensaje = "tiene sobrepeso.";
                break;
            default:
                imcMensaje = "peso no determinado.";
        }

        // Comprobar si es mayor de edad
        String mayorDeEdadMensaje;
        if (persona.esMayorDeEdad()) {
            mayorDeEdadMensaje = "es mayor de edad.";
        } else {
            mayorDeEdadMensaje = "no es mayor de edad.";
        }


        // Mostrar información
        System.out.println(persona);
        
        System.out.println("Está " + imcMensaje);
        
        System.out.println(mayorDeEdadMensaje);
        
        System.out.println(); // Línea en blanco para separación
    }
}


    
    