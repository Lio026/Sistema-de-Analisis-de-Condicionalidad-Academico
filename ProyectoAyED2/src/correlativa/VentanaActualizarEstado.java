package correlativa;
import javax.swing.*;

import contenedoresAyED.Historial;
import contenedoresAyED.ListaMaterias;
import entidades.Alumno;

import java.awt.*;

public class VentanaActualizarEstado extends JFrame {

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;

	 private JPanel datos1;


	 private Container contenedor;
	 private ButtonGroup grupoBotones;
	 private String[] opciones = {"No cursada", "Cursando", "Regular", "Aprobada", "Libre", "Condicional"};
	 private VentanaMateria ventana;
	 private JRadioButton radios[];
	 private JButton btnEnviar; 
	 //armo la ventana para actualizar estados curriculares
	 public VentanaActualizarEstado(String nombre, Historial historial, int materia, VentanaMateria ventana, Alumno a, ListaMaterias b) {
		setTitle("Actualizar estado en la materia " + nombre);
		setSize(300, 300);
		setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
	    setLayout(new BorderLayout());
	    this.contenedor = getContentPane();
	    this.contenedor.setLayout(new BorderLayout());
	    this.ventana =  ventana;
	    armarVentana(historial, materia, a,b);
	    setVisible(true);
	}
	//aca dentro solo armo lo de adentro de la ventana (las opciones de estados curriculares y eel boton de aceptar) 
	private void armarVentana(Historial historial, int materia, Alumno a, ListaMaterias b) {
		this.datos1 = new JPanel();
		datos1.setLayout(new BoxLayout(datos1, BoxLayout.Y_AXIS));
		//esto es para alojar la lista de opciones y que solo pueda ser seleccionada 1 a la vez
		grupoBotones = new ButtonGroup();
		//esto arma una lista de opciones
		this.radios = new JRadioButton[opciones.length];
		for(int i=0; i<opciones.length; i++) {
			//aca creo la opcion con el nombre del estado curricular y lo agrego al grupoBotones
			radios[i] = new JRadioButton(opciones[i]);
			grupoBotones.add(radios[i]);
			//agrego al panel de datos1 el radios[i]
			datos1.add(radios[i]);
		}
		
		//creo un boton para enviar
		this.btnEnviar = new JButton("Enviar");
		btnEnviar.addActionListener(e->{
			//recorro todas las opciones
			for (int i = 0; i < radios.length; i++) {
				//pregunto cual opcion fue seleccionada
				if (radios[i].isSelected()) {
					//como cada indice corresponde al estado curricular, modifico el estado curricular del alumno en "materia" con el valor i
		            historial.CambiarHistorial(materia, i);
		            //esto es para refrescar la ventana donde se muestra el historial academico del alumno
		    		this.ventana.refrescar(a, b);
		        }
			}
		});
		//agrego el boton al panel datos1
		this.datos1.add(btnEnviar);
		//termino agregando todo el panel datos1 al contenedor de mi ventana
		this.contenedor.add(datos1);
	
}
}