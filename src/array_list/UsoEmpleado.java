package array_list;

import java.util.*;

public class UsoEmpleado {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		/*Empleado ListaEmpleados[] = new Empleado[3];
		ListaEmpleados[0] = new Empleado("Ana", 45, 2500);
		ListaEmpleados[1] = new Empleado("Antonio", 55, 2000);
		ListaEmpleados[2] = new Empleado ("Maria", 25, 2600);*/
		
		// Para hacer un array sin tener que saber de antemano cuantos elementos va a tener.
		
		ArrayList<Empleado> ListaEmpleados = new ArrayList<Empleado>();
		//Reserva en memoria espacio para 10 elementos, aunque podras poner mas pero gasto de recursos.
		//ListaEmpleados.ensureCapacity(11); // Si saves que va a a ser mas grande, puedes usar esto para indicar tanaño.
		
		ListaEmpleados.add(new Empleado("Ana", 45, 2500));
		ListaEmpleados.add(new Empleado("Antonio", 55, 2000));
		ListaEmpleados.add(new Empleado("Maria", 25, 2600));
		ListaEmpleados.add(new Empleado("Jaime", 50, 3000));
		ListaEmpleados.add(new Empleado("David", 25, 2600));// Se usa el add para ir añadiendo elementos
		ListaEmpleados.add(new Empleado("Ana", 45, 2500));
		ListaEmpleados.add(new Empleado("Antonio", 55, 2000));
		
		ListaEmpleados.set(1, new Empleado("Olga", 25, 2600));// con set elegimos en que posicion ponerlo
		
		ListaEmpleados.add(new Empleado("Jaime", 50, 3000));
		ListaEmpleados.add(new Empleado("Maria", 25, 2600));
		ListaEmpleados.add(new Empleado("Pedro", 25, 2600));
		
		ListaEmpleados.trimToSize(); //Si has ido haciendo crecer mas el ArrayList de 10 con esto se limpia la memoria ajustando el espacio rfeservado al tamaño real. Aunque podria volver a añadir elementos. 
		
		System.out.println(" Una poscion en concreto " + ListaEmpleados.get(4).dameDatos());
		// el get nos permite acceder a un elemento en concreto.
		
		System.out.println(ListaEmpleados.size()+ " Elemeotos en total"); // Nos dice el tamaño total del ArrayList
		
		/*for (Empleado e: ListaEmpleados) { // El for e es el mas comodo para ArrayList por no saber su final seguro.
			System.out.println(e.dameDatos());
		}*/
		
		// otra manera de recorrer un ArrayList o una coleccion se puede usar un Iterador.
		Iterator<Empleado> miIterador = ListaEmpleados.iterator();
		while (miIterador.hasNext()) {
			System.out.println(miIterador.next().dameDatos());
		}
		
		/*for (int i = 0; i<ListaEmpleados.size(); i++) {  //aunque podemos usar un for normal
			Empleado e = ListaEmpleados.get(i); // creamos el objeto (e) de tipo Empleado y le asignamos un elemento del ArrayList
			System.out.println(e.dameDatos());
		}*/
		
		// podriamos pasar todos los dataos de un ArryList a un Array convencional.
		
		/*Empleado arrayEmpleados[] = new Empleado[ListaEmpleados.size()];
		ListaEmpleados.toArray(arrayEmpleados);
		for (int i = 0; i < arrayEmpleados.length; i++) {
			System.out.println(arrayEmpleados[i].dameDatos());
		}*/
		
	}

}

class Empleado {
	
	public Empleado (String nombre, int edad, double salario) {
	// Hay que copiar los argumentos del constructor a variables para que el metodo (en este caso dameDatos) las pueda usar.
		suNombre = nombre; // Si no quieres usar el mismo nombre para la variable que el argumento.
		this.edad = edad; // Si quieres usar el mismo nombre para la variable que el argumento.
		suSalario = salario;
	}
	
	public String dameDatos() { // Necesario para poder leer los datos de un array o ArrayList. Si no, da una informacion inutil
		return "El empleado se llama " + suNombre + ". Tiene " + edad + " años. Y un salario de " + suSalario + "€.";
	}
	
	private String suNombre;
	private int edad;
	private double suSalario;
}