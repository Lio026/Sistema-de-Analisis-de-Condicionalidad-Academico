package entidades;

public class MateriaDelAlumno {
//atributos 
	int Materia;
	int EstadoCurricular;
	//constructor 
	public MateriaDelAlumno(int Materia  , int EstadoCurricular) {
		this.Materia = Materia;
		this.EstadoCurricular = EstadoCurricular;
	}
	public int getMateria() {
		return this.Materia;
	}
	public int getEstadoCurricular() {
		return this.EstadoCurricular;
	}
	public void setMateria(int Materia) {
		this.Materia = Materia;
	}
	public void setEstadoCurricular(int EstadoCurricular) {
		this.EstadoCurricular = EstadoCurricular;
	}
	public String toString() {
		return (" Materia: "+ this.Materia + "\n EstadoCurricular: "+ this.EstadoCurricular);
	}
}
