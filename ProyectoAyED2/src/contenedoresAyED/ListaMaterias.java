package contenedoresAyED;

import java.io.*;


import correlativa.Materias;

public class ListaMaterias extends Lista1DLinkedL{

	public ListaMaterias() {
		super();
	}
	
	public void cargarListaTXT() {
		try (BufferedReader br = new BufferedReader(new FileReader("recursos/materias.txt"))) {
	       String linea;
	       int i=0;
	       while((linea=br.readLine())!= null) {
	    	   String[]partes = linea.split(",");
	    	   Materias elemento= new Materias(Integer.valueOf(partes[0]), partes[1], partes[2]);
	    	   insertar(elemento, i);
	    	   i++;
	       }

	    } catch (IOException e) {
	        System.out.println("Error: " + e);
	    }
	}
	public boolean iguales(Object elementoL, Object elemento) {
		Materias a = (Materias)elementoL;
		Materias b = (Materias)elemento;
		
		
		return (a.getCodigo()==b.getCodigo() || a.getNombre().equals(b.getNombre()));
	}
	
	public String devolverNombreMateria(int codigo) {
		Materias aux = (Materias)devolver(buscar(new Materias(codigo,null,null)));
		return aux.getNombre();
	}
	

}
