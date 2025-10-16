package com.mx.Persona;

import java.util.Random;

public class Persona {
    // Atributos con modificador de acceso privado
    private String nombre;
    private int edad;
    private String DNI;
    private char sexo; // H para hombre, M para mujer
    private double peso;
    private double altura;

    // Constante para el sexo por defecto
    private static final char SEXO_DEFECTO = 'H';

    // Constantes para IMC
    private static final int BAJO_PESO = -1;
    private static final int PESO_IDEAL = 0;
    private static final int SOBREPESO = 1;

    // Constructor por defecto
    public Persona() {
        this.nombre = "";
        this.edad = 0;
        this.sexo = SEXO_DEFECTO;
        this.peso = 0.0;
        this.altura = 0.0;
        this.DNI = generaDNI();
    }

    // Constructor con nombre, edad y sexo
    public Persona(String nombre, int edad, char sexo) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = comprobarSexo(sexo);
        this.peso = 0.0;
        this.altura = 0.0;
        this.DNI = generaDNI();
    }

    // Constructor con todos los atributos
    public Persona(String nombre, int edad, char sexo, double peso, double altura) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = comprobarSexo(sexo);
        this.peso = peso;
        this.altura = altura;
        this.DNI = generaDNI();
    }

    // Método para calcular IMC
    public int calcularIMC() {
        double imc = peso / Math.pow(altura / 100, 2); // altura en metros
        if (imc < 20) {
            return BAJO_PESO;
        } else if (imc >= 20 && imc <= 25) {
            return PESO_IDEAL;
        } else {
            return SOBREPESO;
        }
    }

    // Método para comprobar si es mayor de edad
    public boolean esMayorDeEdad() {
        return edad >= 18;
    }

    // Método para comprobar el sexo
    private char comprobarSexo(char sexo) {
        return (sexo == 'H' || sexo == 'M') ? sexo : SEXO_DEFECTO;
    }

    // Método toString
    @Override
    public String toString() {
        return "Persona{" +
                "nombre='" + nombre + '\'' +
                ", edad=" + edad +
                ", DNI='" + DNI + '\'' +
                ", sexo=" + sexo +
                ", peso=" + peso +
                ", altura=" + altura +
                '}';
    }

    // Método para generar el DNI
    private String generaDNI() {
        Random random = new Random();
        int numero = random.nextInt(100000000); // Número de 8 cifras
        char letra = calculateDniLetter(numero);
        return String.format("%08d%c", numero, letra);
    }

    // Método auxiliar para calcular la letra del DNI
    private char calculateDniLetter(int numero) {
        char[] letras = {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D',
                         'X', 'B', 'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K'};
        return letras[numero % 23];
    }

    // Métodos set
    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public void setSexo(char sexo) {
        this.sexo = comprobarSexo(sexo);
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }
}

