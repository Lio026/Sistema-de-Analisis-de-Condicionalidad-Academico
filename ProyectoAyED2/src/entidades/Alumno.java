package entidades;

import contenedoresAyED.Historial;

public class Alumno {
//atributos 
	private int Numero;
	private String Nombre;
	private int Dni;
	private Historial HistorialAcademico;
//constructos 
	

	public Alumno(int Numero) {
		this.Numero = Numero;
		this.Nombre = null;
		this.Dni = 0;
		this.HistorialAcademico = null;
	}

public Alumno(int Numero , String Nombre , int Dni ) {
	this.Numero = Numero;
	this.Nombre = Nombre;
	this.Dni = Dni;
	this.HistorialAcademico = new Historial();
	HistorialAcademico.insertar(this.Numero);
}


public Historial getHistorialAcademico() {
	return HistorialAcademico;
}


public int getNumero() {
	return this.Numero;
	}
	public String getNombre() {
		return this.Nombre;
	}
	public int getDni() {
		return this.Dni;
	}
	public void setNumero(int Numero) {
		this.Numero = Numero;
	}
	public void setNombre(String Nombre) {
		this.Nombre = Nombre;
	}
	public void setDni(int Dni) {
		this.Dni = Dni;
	}
	public String toString() {
		return ("Numero: "+ this.Numero + "Nombre: "+ this.Nombre + "Dni"+ this.Dni);
	}
	
}