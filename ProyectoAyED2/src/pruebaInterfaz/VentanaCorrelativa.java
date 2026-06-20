package pruebaInterfaz;

import contenedoresAyED.*;
import entidades.Alumno;
import grafoDirigido.GrafoDirigido;

public class VentanaCorrelativa {
	private Historial Lis;
	private GrafoDirigido Graf; 
	
	public void Condicionalidad(Alumno A,String Materia,GrafoDirigido Graf) {
		this.Lis=A.getHistorialAcademico();
		this.Graf=Graf;
		 
		
	}

}
