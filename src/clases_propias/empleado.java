package clases_propias;

import java.util.Date;
import java.util.GregorianCalendar;

public class empleado implements Comparable, trabajadores/*extends persona*/ {
	
	public empleado(String nom, double sue, int agno, int mes, int dia) {
		
		//super(nom);
		nombre=nom;
		
		sueldo=sue;
		
		GregorianCalendar calendario = new GregorianCalendar(agno, mes-1, dia);
		
		altaContrato = calendario.getTime();
		
		++IdSiguiente;
		 
		Id=IdSiguiente; 
	}
	
	public empleado(String nom) {
	
		this(nom, 35000, 1998, 12, 1);
	}
		
	public String dameDescripcion() {
		
		return "Este empleado tiene un Id = " + Id + " con un sueldo= " + sueldo;
	}
	
	public double dameSueldo() {
		
		return sueldo;
		
	}
	
public String dameNombre() {
		
		return nombre + ", Id: " + Id;
	}
	
	public Date dameFechaContrato() {
		
		return altaContrato;
		
	}
	public void AumentaSueldo(double porcentaje) {
		
		sueldo=sueldo * (1 + (porcentaje / 100));
		
	}
	
	public int compareTo(Object miObjeto) {
		
		empleado otroEmpleado=(empleado) miObjeto;
		
		if(this.sueldo<otroEmpleado.sueldo) {
		
		return -1;
				
		}
		
		if(this.sueldo>otroEmpleado.sueldo) {
			
			return 1;
			
		}
		
		return 0;
	}
	
	public double estableceBonus(double gratificacion) {
		
		return trabajadores.bonusBase + gratificacion;
	}
	
	private String nombre;
	
	private double sueldo;
	
	private Date altaContrato;
	
	private static int IdSiguiente;
	
	private int Id;
	
}


