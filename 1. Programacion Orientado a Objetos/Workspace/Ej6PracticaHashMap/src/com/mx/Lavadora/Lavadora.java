package com.mx.Lavadora;

public class Lavadora {

	// Atributos
	// Estado
	private int clave; // Sera la KEY del HashMap
	private String marca;
	private String color;
	private double precio; 
	private int capacidad;
	
//Constructores 	
	/* A partir de 2 o mas metodos constructores se le denomina/conoce como 
	 sobrecarga de constructores/metodos */
	public Lavadora() {
	}

	public Lavadora(int clave) {
		this.clave = clave;
	}

	public Lavadora(int clave, String marca, String color, double precio, int capacidad) {
		this.clave = clave;
		this.marca = marca;
		this.color = color;
		this.precio = precio;
		this.capacidad = capacidad;
	}

//*se le conoce como un metodo sobreescruito 
//Sobreescritura de metodos	
	@Override
	public String toString() {
		return "Lavadora [clave=" + clave + ", marca=" + marca + ", color=" + color + ", precio=" + precio
				+ ", capacidad=" + capacidad + "]\n";
	}

	public int getClave() {
		return clave;
	}

	public void setClave(int clave) {
		this.clave = clave;
	}

	public String getMarca() {
		return marca;
	}

	public void setMarca(String marca) {
		this.marca = marca;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getCapacidad() {
		return capacidad;
	}

	public void setCapacidad(int capacidad) {
		this.capacidad = capacidad;
	}

}
