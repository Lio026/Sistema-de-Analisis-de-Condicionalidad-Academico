package contenedoresAyED;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import entidades.Alumno;

public class ListaAlumnos extends Lista1DLinkedL{
	
	
	public ListaAlumnos() {
		super();
	}
	
	
	public void CargaListaAlumnos() {
		//Lee un archivo llamado alumnos.txt
		try (BufferedReader br = new BufferedReader(new FileReader("recursos/alumnos.txt"))) {
		       String linea;
		       int i=0;
		       //lee todo el archivo hasta llegar a la ultima linea
		       while((linea=br.readLine())!= null) {
		    	   //divide la linea por el signo ";" separando en 3 partes los datos de un alumno
		    	   String[]partes = linea.split(";");
		    	   //Crea al alumno y lo inserta siempre y cuando no exista un alumno con el mismo id
		    	   Alumno elemento= new Alumno(Integer.valueOf(partes[0]), partes[1], Integer.valueOf(partes[2]));
		    	   if(buscar(elemento)==-1) {
		    		   insertar(elemento, i);
		    	   }else System.out.println("Error...alumno ya existente...se omite");
		    	   i++;
		       }

		    } catch (IOException e) {
		        System.out.println("Error: " + e);
		    }
	}
	public boolean iguales(Object elementoL, Object elemento) {
		Alumno alumno1 = (Alumno)elementoL;
		Alumno alumno2 = (Alumno)elemento;
		return (alumno1.getNumero() == alumno2.getNumero());
	}

}
