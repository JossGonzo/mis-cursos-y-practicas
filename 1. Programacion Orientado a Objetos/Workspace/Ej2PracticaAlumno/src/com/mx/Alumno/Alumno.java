package com.mx.Alumno;//Nombre del paquete donde se encuentra la clase 

public class Alumno {//Clase publica con nombre para la interaccion de objetos

	//Atributos
	private int matricula;
	private String nombre; 
	private String app;
	private String profesion; 
	private String ciudad;
	private int edad;
	private String salon;

	//Metodos constructores
	//Vacio
	public Alumno() {
	}
	//Parametrizado
	public Alumno(int matricula, String nombre, String app, String profesion, String ciudad, int edad, String salon) {
		this.matricula = matricula;
		this.nombre = nombre;
		this.app = app;
		this.profesion = profesion;
		this.ciudad = ciudad;
		this.edad = edad;
		this.salon = salon;
	}
//Metodo toString que muestra los datos almacenados en una lista
	@Override
	public String toString() {
		return "Alumno [matricula=" + matricula + ", nombre=" + nombre + ", app=" + app + ", profesion=" + profesion
				+ ", ciudad=" + ciudad + ", edad=" + edad + ", salon=" + salon + "]\n";
	}

	
//Metodos Getter & setter para la interaccion del objeto
	public int getMatricula() {
		return matricula;
	}

	public void setMatricula(int matricula) {
		this.matricula = matricula;
	}

	public String getNombre() {
		return nombre;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public String getApp() {
		return app;
	}

	public void setApp(String app) {
		this.app = app;
	}

	public String getProfesion() {
		return profesion;
	}

	public void setProfesion(String profesion) {
		this.profesion = profesion;
	}

	public String getCiudad() {
		return ciudad;
	}

	public void setCiudad(String ciudad) {
		this.ciudad = ciudad;
	}

	public int getEdad() {
		return edad;
	}

	public void setEdad(int edad) {
		this.edad = edad;
	}

	public String getSalon() {
		return salon;
	}

	public void setSalon(String salon) {
		this.salon = salon;
	} 
	
}
