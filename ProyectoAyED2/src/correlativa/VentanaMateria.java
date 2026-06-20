package correlativa;

import javax.swing.*;

import contenedoresAyED.ListaMaterias;
import entidades.Alumno;
import entidades.MateriaDelAlumno;

import java.awt.*;

public class VentanaMateria extends JFrame {
	/**
	 * 
	 */
	 private static final long serialVersionUID = 1L;
	 private JPanel datos1, fila;
	 private JScrollPane scroll;
	 private JLabel etiqueta1, materia, estadito;
	 private Container contenedor;
	 private JButton alumno;
	 
	 //aca creo la ventana que mostrara el historial academico del alumno
	public VentanaMateria(Alumno a, ListaMaterias b) {
		setTitle("Detalles del alumno " + a.getNombre());
		setSize(200, 200);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    setLayout(new BorderLayout());
	    this.contenedor = getContentPane();
        this.contenedor.setLayout(new BorderLayout());
	    
       
	    armarPanelMaterias(a, b);
	    setVisible(true);
	    
	}
	
	//esto es para volver a dibujar todo el panel por si hay datos nuevos
	public void refrescar(Alumno a, ListaMaterias b) {
		this.contenedor.removeAll();// remueve el scroll viejo
	    armarPanelMaterias(a, b);
	    this.contenedor.revalidate(); // le dice a Swing que redibuje
	    this.contenedor.repaint();
	}
	
	//armo la lista de materias del alumno
	private void armarPanelMaterias(Alumno a, ListaMaterias b) {
		 this.datos1 = new JPanel();
		 this.etiqueta1 = new JLabel("Materias");
		 datos1.setLayout(new BoxLayout(this.datos1, BoxLayout.Y_AXIS));
		 int i=0;
		 
		 //aca se crea toda la lista de materias
		 while(i!=a.getHistorialAcademico().tamanio()) {
			 	//obntengo la materia del alumno
				MateriaDelAlumno aux = (MateriaDelAlumno)a.getHistorialAcademico().devolver(i);
				
				//creo una fila de 3 columnas para los datos
				this.fila = new JPanel(new GridLayout(1,3,3,3));
				//esto es para obtener el nombre de la materia
				String nombre = b.devolverNombreMateria(aux.getMateria());
				//creo una etiqueta con el nombre de esa materia
				this.materia = new JLabel(nombre);
				
				//esto es para saber el estado curricular del alumno pero en forma de string
				String estado = estadoCurricular(aux.getEstadoCurricular());
				
				this.estadito = new JLabel (estado);
				
				//creo un boton para cambiar el estado curricular en una materia
				this.alumno = new JButton("cambiar estado");
				//al hacer click abrira una ventana para dicha operacion
				alumno.addActionListener(e -> new VentanaActualizarEstado(nombre, a.getHistorialAcademico(), aux.getMateria(), this, a, b));
				
				//agrego todos estos datos a la fila
				fila.add(materia);
				fila.add(estadito);
				fila.add(alumno);
				//agrego al panel datos1 la fila
				this.datos1.add(fila);
				i++;
			}
		 //esto es para que el panel datos1 tenga un scroll en caso de que sean muchos datos
		 this.scroll = new JScrollPane(datos1);
		 //agrego tanto la etiqueta1 y el scroll al contenedor de la ventana
		 this.contenedor.add(this.etiqueta1, BorderLayout.NORTH);
		 this.contenedor.add(scroll, BorderLayout.CENTER);
		 
	}
	
	//esto es solo para obtener el string equivalente del int estadoCurricular de MateriaDelAlumno
	private String estadoCurricular(int estadoCurricular) {
		String rta=null;
		switch(estadoCurricular) {
			case 0: rta="No cursada";break;
			case 1: rta="Cursando";break;
			case 2: rta="Regular";break;
			case 3: rta="Aprobado";break;
			case 4: rta="Libre";break;
			case 5: rta="Desaprobado";break;
		}
		return rta;
	}
}
