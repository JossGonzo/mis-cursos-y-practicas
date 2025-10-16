package com.mx.Computarora;//Nombre del paquete donde se almacena la clase

public class Computadora {
	/*
	 * Clase Computadora con modificador de acceso de tipo publico para el acceso de
	 * cualquier parte del proyecto
	 */

//Atributos
	private String marca;
	private String modelo;
	private double precio;
	private int ram;
	private String capacidad;
	
//Constructores
	
	//Vacio
	public Computadora() {
	}
	
	//Parametrizado
	public Computadora(String marca, String modelo, double precio, int ram, String capacidad) {
		this.marca = marca;
		this.modelo = modelo;
		this.precio = precio;
		this.ram = ram;
		this.capacidad = capacidad;
	}
	
//Metodo toString 
	@Override
	public String toString() {
		return "Computadora [marca=" + marca + ", modelo=" + modelo + ", precio=" + precio + ", ram=" + ram
				+ ", capacidad=" + capacidad + "]\n";
	}
	
//Metodos Getters & Setters 
	
	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getModelo() {
		return modelo;
	}

	public void setModelo(String modelo) {
		this.modelo = modelo;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getRam() {
		return ram;
	}

	public void setRam(int ram) {
		this.ram = ram;
	}

	public String getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(String capacidad) {
		this.capacidad = capacidad;
	}

}
