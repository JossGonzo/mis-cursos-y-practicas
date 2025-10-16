package com.mx.HashMap;

public class Mueble {

	private String nombre; //clave / key
	private String color;
	private String material;
	private double precio;
	private int noPïezas;
	private String ubicacion;

	public Mueble() {
	}
	
	//Constructor que sera tomado como clave / Clase contenedora
	
	public Mueble(String nombre) {
		this.nombre = nombre;
	}

	public Mueble(String nombre, String color, String material, double precio, int noPïezas, String ubicacion) {
		this.nombre = nombre;
		this.color = color;
		this.material = material;
		this.precio = precio;
		this.noPïezas = noPïezas;
		this.ubicacion = ubicacion;
	}

	

	@Override
	public String toString() {
		return "  Mueble [Nombre: " + nombre + ", Color: " + color + ", Material: " + material + ", Precio:" + precio
				+ ", Numero de Piezas: " + noPïezas + ", Ubicacion:" + ubicacion + "]\n\n";
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public String getMaterial() {
		return material;
	}

	public void setMaterial(String material) {
		this.material = material;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public int getNoPïezas() {
		return noPïezas;
	}

	public void setNoPïezas(int noPïezas) {
		this.noPïezas = noPïezas;
	}

	public String getUbicacion() {
		return ubicacion;
	}

	public void setUbicacion(String ubicacion) {
		this.ubicacion = ubicacion;
	}

}
