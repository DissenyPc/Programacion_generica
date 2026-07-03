package clases_propias;

public class Pareja<T> { 
// Para que sea clase generica hay que poner entre los corchetes angulares un objeto genenrico por combenio se usa una letra mayuscula, la T, U, K

	public Pareja() {
		primero=null; // por ejemplo. constructor muy sencillo
		
	}
	
	public void setPrimero(T nuevoValor) { // seria un metodo seter que le da un valor a primero, el que reciva por parametros
		
		primero = nuevoValor;
	}
	
	public T getPrimero() { // metodo geter para tomar el valor que hay en primero
		return primero;
	}
	
	private T primero; //Creamos un objeto de tipo T (generico como el que nos hemos inventado en la clase) al que llamamos primero.
}

