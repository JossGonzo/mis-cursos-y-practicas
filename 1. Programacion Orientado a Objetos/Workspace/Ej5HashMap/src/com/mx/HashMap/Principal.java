package com.mx.HashMap;

public class Principal {

	public static void main(String[] args) {
		
		Mueble m1 = new Mueble("Alacena" , "cafe", "MDF", 5500.25, 1, "Cocina");
		Mueble m2 = new Mueble("Silla", "negra", "cuero", 1500.75, 4, "Comedor");
		Mueble m3 = new Mueble("Mesa", "blanca", "madera", 2500.00, 1, "Comedor");
		Mueble m4 = new Mueble("Sofa", "gris", "microfibra", 12000.50, 1, "Sala");
		Mueble m5 = new Mueble("Escritorio", "pino", "madera", 3500.00, 1, "Oficina");
		Mueble m6 = new Mueble("Cama", "blanca", "melamina", 8000.00, 1, "Dormitorio");
		Mueble m7 = new Mueble("Librero", "negro", "MDF", 4000.00, 1, "Estudio");
		Mueble m8 = new Mueble("Mesita de noche", "cafe", "madera", 1800.50, 1, "Dormitorio");
		Mueble m9 = new Mueble("Comoda", "blanca ", "melamina", 5000.00, 1, "Dormitorio");
		Mueble m10 = new Mueble("Rack para TV", "gris", "madera", 6000.00, 1, "Sala");

		Mueble mueble = null;
		
		Implementacion imp = new Implementacion();
		
		//Guardar 
		 imp.guardar(m1);
		 imp.guardar(m2);
		 imp.guardar(m3);
		 imp.guardar(m4);
		 imp.guardar(m5);
		 imp.guardar(m6);
		 imp.guardar(m7);
		 imp.guardar(m8);
		 imp.guardar(m9);
		 imp.guardar(m10);
		 
		 
		 //Mostrar 
		 imp.mostrar();
		 
		 //buscar
		 mueble = new Mueble("Alacena");
		 mueble = imp.buscar(mueble);
		 System.out.println(mueble);
		 
		 //Editar
		 mueble = new Mueble("Alacena");
		 mueble = imp.buscar(mueble);
		 mueble.setColor("verde jade");
		 
		 System.out.println("Mueble actualizado");
		 System.out.println(mueble);
		 
		 //Eliminar
		 mueble = new Mueble("Alacena");
		 mueble = imp.buscar(mueble);
		 imp.eliminar(mueble);
		 
		 System.err.println("Mueble Eliminado");
		 
		 imp.mostrar();
		 
		 imp.contar();
	}

}
