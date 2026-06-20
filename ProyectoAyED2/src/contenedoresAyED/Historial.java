package contenedoresAyED;

import java.io.BufferedReader;
import java.io.FileReader;

import correlativa.Materias;
import entidades.MateriaDelAlumno;
import recursosAyED.NodoDoble;

public class Historial extends Lista1DLinkedL{

	public void insertar (int Numero) {// nuevo insertar (ruta) seria el archivo txt que recibe 
		try {
			String ruta = "recursos/historial_"+ Numero +".txt";
			FileReader archivo = new FileReader(ruta);
			BufferedReader lector = new BufferedReader(archivo);
			int pos = 0 ; 
			String leerlinea ;
			while ((leerlinea = lector.readLine())!= null) {
				String [] pedacitos = leerlinea.split(";");
				int Materia = Integer.parseInt(pedacitos[0].strip());//el sprit hace esto Si entra el texto " 3 ", el .strip() lo convierte mágicamente en "3"
				int EstadoCurricular = Integer.parseInt(pedacitos[1].strip());
				MateriaDelAlumno Ai = new MateriaDelAlumno(Materia,EstadoCurricular);
				super.insertar(Ai, pos);
				pos++;
			}
		}
			catch (Exception e) {
				System.out.println("Error atrapado:");
			}
			
		}
	@Override
	public boolean iguales(Object elementoL, Object elemento) {
		MateriaDelAlumno a1 = (MateriaDelAlumno)elementoL;
		MateriaDelAlumno a2 = (MateriaDelAlumno)elemento;
		return(a1.getMateria() == a2.getMateria());
	}
	
	public void CambiarHistorial(int materia, int valor) {
		int pos = super.buscar(new MateriaDelAlumno(materia, 0));
		if(pos!=-1) {
			MateriaDelAlumno aux = (MateriaDelAlumno)super.devolver(pos);
			aux.setEstadoCurricular(valor);
		}
	}
	

}
