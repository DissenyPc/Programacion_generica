package clases_propias;

public class MetodosGenericos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		String nombres[]= {"Jaime", "David", "Carmen", "Eva"};
		System.out.println(MisMatrices.getElementos(nombres));
		/* podria tambien ponerse antes del nombre del metodo (getElementos) <String>*/
		Integer numeros[] = {1, 2, 3, 4, 5, 6};
		System.out.print(MisMatrices.getElementos(numeros)); // Los metodos genericos no aceptan objetos primitivos hay que usar sus embolotorios. en lugat de int hay que usar Integer...
		empleado ListaEmpleados[] = {new empleado ("David"),
				new empleado ("David"),
				new empleado ("David"),
				new empleado ("David"),
				new empleado ("David"),
				new empleado ("David"),
				new empleado ("David"),
		};
		System.out.println(MisMatrices.getElementos(ListaEmpleados));
	}

}
//Los metodos genericos no adoptan la herencia automaticamente si hace falta hay que forzarla con los tipos comodin
// ejemplo: public satatic <t> String getElementos(Pareja<? extends Empleado> p){ ...}
// donde el ? indica cualquier metodo y luego que extend(herede) de en este caso Empleado.

class MisMatrices {
	
	public static <T> String getElementos(T[] a) { 
		/* publico para accesible desde fuera, static para no tener que instanciarlo, 
		 * getElemento es elnombre que le damos recibira un parametro de tipo T[] (osea generico y array) al 
		 * que llamamos a; 
		*/
		return "El Array tiene " + a.length + " elementos";
	}
	
}
