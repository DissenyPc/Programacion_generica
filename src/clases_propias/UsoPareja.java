package clases_propias;

public class UsoPareja {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		Pareja<String> una = new Pareja<String>();// Aqui, al instanciar con String, cambiamos el objeto generico T por String.
		una.setPrimero("Jaime");
		System.out.println(una.getPrimero());
		
		Persona pers1 = new  Persona("david");
		Pareja<Persona> dos = new Pareja<Persona>();
		dos.setPrimero(pers1);
		System.out.println(dos.getPrimero());
	}

}

class Persona {
	
	public Persona(String nombre) {
		this.nombre = nombre;
	}
	
	public String toString() { // Sin este metodo, en el que sobreescrivimos el metodo String toString,no nos devolveria david si no un objeto.
		return nombre;
	}
	
	private String nombre;
}
