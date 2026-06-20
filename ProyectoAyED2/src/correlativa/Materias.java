package correlativa;

public class Materias {
	private int Codigo;
	private String Nombre;
	private String Anio;
	
	
	public Materias(int codigo, String nombre, String anio) {
		Codigo = codigo;
		Nombre = nombre;
		Anio = anio;
	}
	public int getCodigo() {
		return Codigo;
	}
	public void setCodigo(int codigo) {
		Codigo = codigo;
	}
	public String getNombre() {
		return Nombre;
	}
	public void setNombre(String nombre) {
		Nombre = nombre;
	}
	public String getAnio() {
		return Anio;
	}
	public void setAnio(String anio) {
		Anio = anio;
	}
	
	public String toString() {
		return "Codigo: " + getCodigo() +  ", Nombre: " + getNombre() + ", Anio: " + getAnio();
	}
}
