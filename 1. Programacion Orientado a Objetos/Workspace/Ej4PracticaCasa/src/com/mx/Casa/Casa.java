package com.mx.Casa;

public class Casa {

	// Atributos
	private String color;
	private int noPisos;
	private double precio;
	private String direccion;
	private int noHabitaciones;

	public Casa() {
	}

	public Casa(String color, int noPisos, double precio, String direccion, int noHabitaciones) {
		this.color = color;
		this.noPisos = noPisos;
		this.precio = precio;
		this.direccion = direccion;
		this.noHabitaciones = noHabitaciones;
	}

	@Override
	public String toString() {
		return "Casa [color=" + color + ", noPisos=" + noPisos + ", precio=" + precio + ", direccion=" + direccion
				+ ", noHabitaciones=" + noHabitaciones + "]\n";
	}

	public String getColor() {
		return color;
	}

	public void setColor(String color) {
		this.color = color;
	}

	public int getNoPisos() {
		return noPisos;
	}

	public void setNoPisos(int noPisos) {
		this.noPisos = noPisos;
	}

	public double getPrecio() {
		return precio;
	}

	public void setPrecio(double precio) {
		this.precio = precio;
	}

	public String getDireccion() {
		return direccion;
	}

	public void setDireccion(String direccion) {
		this.direccion = direccion;
	}

	public int getNoHabitaciones() {
		return noHabitaciones;
	}

	public void setNoHabitaciones(int noHabitaciones) {
		this.noHabitaciones = noHabitaciones;
	}

}
