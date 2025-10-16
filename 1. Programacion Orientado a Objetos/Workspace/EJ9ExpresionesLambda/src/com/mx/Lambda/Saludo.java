package com.mx.Lambda;

@FunctionalInterface //Indica que la interface solo puede contener un metodo abstracto
public interface Saludo  {

	public String saludar(String saludo, String despedida);	
	
	//public String saludar(String saludo);	 
}
