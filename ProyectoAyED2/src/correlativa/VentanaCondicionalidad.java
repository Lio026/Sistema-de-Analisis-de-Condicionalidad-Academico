package correlativa;

import java.awt.BorderLayout;
import java.awt.Container;
import java.awt.Dimension;
import java.awt.GridLayout;

import javax.swing.*;

import contenedoresAyED.ListaAlumnos;
import contenedoresAyED.ListaMaterias;
import entidades.Alumno;
import entidades.MateriaDelAlumno;
import grafoDirigido.GrafoDirigido;

public class VentanaCondicionalidad extends JFrame{

	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ListaAlumnos list;
	private ListaMaterias listM;
	private GrafoDirigido grafo;
	private Container contenedor;
	private JTextField campo1, campo2;
	private JTextArea rta;
	private JButton confirmar;
	private JPanel panelDatos, panelBoton;
	private JLabel texto1, texto2, texto3;
	
	//Aca se arma la ventana para la condicionalidad de un alumno
	public VentanaCondicionalidad(ListaAlumnos a, GrafoDirigido d, ListaMaterias l) {
		setTitle("App para condicionalidad");
		setSize(1000, 1000);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.contenedor = getContentPane();
		this.contenedor.setLayout(new BorderLayout());
		this.list=a;
		this.grafo=d;
		this.listM=l;
		armarPanelDatos();
		setVisible(true);
	}
	
	//Aca armo el contenido de la ventana para dar la condicionalidad a un alumno
	private void armarPanelDatos() {
		this.campo1=new JTextField();
		this.campo2=new JTextField();
		this.texto1 = new JLabel("  Ingrese id del alumno:");
		this.texto2 = new JLabel("  Ingrese materia que quiere cursar condicional:");
		this.texto3 = new JLabel("Resultado:");
		this.rta=new JTextArea(50, 100);
		this.rta.setEditable(false);
		this.confirmar = new JButton("Confirmar");
		confirmar.setSize(new Dimension(50,50));
		this.panelDatos = new JPanel(new GridLayout(3, 2)); // solo 3 filas ahora
		
		/*
		 * agrego todos lo botones y campos de texto al panel de datos
		 * */
		this.panelDatos.add(texto1);
		this.panelDatos.add(campo1);
		this.panelDatos.add(texto2);
		this.panelDatos.add(campo2);
		this.panelDatos.add(texto3);
		this.panelDatos.add(rta);
		
		/*aqui es para que el boton tenga un tamanio normal, porque al meterlo al gridLayout, esto va a buscar que todos
		*ocupen el mismo tamanio en el layout
		*/
		this.panelBoton = new JPanel(); 
		panelBoton.add(confirmar);        
		
		//aca agrego el panel de datos y el panel del boton a la ventana principal
		this.contenedor.add(panelDatos, BorderLayout.CENTER);
		this.contenedor.add(panelBoton, BorderLayout.SOUTH);
		
		//aca se empieza a analizar la condicionalidad de un alumno
		this.confirmar.addActionListener(e->{
			//esto es para controlar que se inserten datos en ambos campos de texto
			if(campo1.getText().isEmpty() || campo2.getText().isEmpty()) {
				JOptionPane.showMessageDialog(this, "Por favor, completa ambos espacios de texto...");
				return;
			}
			String llegada = campo2.getText(); //materia a considerar condicionalidad
			int cont=0; //para contar la cantidad de correlativas aprobadas que no cumple
			int estado=0; //para el estado curricular
			int id = Integer.valueOf(campo1.getText()); // id del alumno
			
			
			try{
				Alumno aux1 = new Alumno(id);//creo un alumno a buscar
				Materias aux2 = new Materias(0, llegada, null); // creo una materia a buscar
				
				int pos = list.buscar(aux1); //posicion del alumno a buscar
				if(pos ==-1) {
					this.rta.setText("El alumno no existe");
					return;
				}
				Alumno alum = (Alumno)list.devolver(pos);//alumno a analizar si dar condicionalidad o no
				
				int posMateria = listM.buscar(aux2); //busco si existe la materia
				
				if(posMateria ==-1) {
					this.rta.setText("La materia no existe");
					return;
				}
				if(posMateria == 0 || posMateria == 1) {
					rta.setText("No cumple la regla 3 : No se pueden pedir condicionalidad en materias criticas");
					return;
				}
				
				// busco en la lista de materias la materia a pedir condicionalidad
				Materias materia2 = (Materias) listM.devolver(posMateria);
				boolean estaLibre=false; //para poder estudiar la regla 5
				
				//busco la materia en el historial del alumno
				int posEnHistorial = alum.getHistorialAcademico().buscar(new MateriaDelAlumno(materia2.getCodigo(), 0));
				MateriaDelAlumno materiaABuscar=null;
				
				if(posEnHistorial == -1) {
				    estaLibre = false; // nunca curso la materia
				    //si no la curso, la agrego a su historial
				    alum.getHistorialAcademico().insertar(new MateriaDelAlumno(materia2.getCodigo(),0), 0);
				} else {
					//veo la materia en el historial del alumno
				     materiaABuscar = (MateriaDelAlumno) alum.getHistorialAcademico().devolver(posEnHistorial);
				}
				
				//esto es para solo dar condicionalidad a las materias en las que nunca curso o que este libre
				if(materiaABuscar.getEstadoCurricular()!=0 && materiaABuscar.getEstadoCurricular()!=4 ) {
					this.rta.setText("El alumno no esta ni libre y si ha cursado esta materia, no se tiene por que dar condicionalidad");
					return;
				 }
				 //me fijo si el alumno quedo libre en esa materia
				if(materiaABuscar.getEstadoCurricular()==4) {
					estaLibre=true;
				}
				
				//recorro la matriz del grafo
				for(int i=0; i<this.grafo.getOrden();i++) {
					double condicion = this.grafo.devolver(i, posMateria); //me fijo en la matriz el valor en [i][posMateria]
						if(condicion!=1000000.0){ //me fijo si hay conexion entre las materias
							 //me fijo que no sera una materia de primer cuatri del primer año
								int posM = alum.getHistorialAcademico().buscar(new MateriaDelAlumno(i+1,0));
								if(pos==-1) {
									this.rta.setText("Esta materia no ha sido cursada por el alumno..." + listM.devolverNombreMateria(i+1));
									return;
								}
								//busco la materia correlativa en el historial del alumno
								MateriaDelAlumno aux3 = (MateriaDelAlumno)alum.getHistorialAcademico().devolver(posM);
								//obtengo el estado curricular
								estado=aux3.getEstadoCurricular();
								if(condicion==1) { //correlativa regular
									if(estaLibre){ //el alumno estaba libre en la materia que quiere condicionalidad?
										if(estado!=3) { //si estaba libre, tiene esa correlativa aprobada?
											this.rta.setText("No cumple la regla 5: si la materia que quiere cursar condicional el alumno esta libre," + "\n" + "entonces tiene que tener aprobadas todas las materias regulares");
											return;
										}
									}//no estaba libre
									else if(estado == 0 ||  estado == 4) {//el alumno por lo menos curso la materia?
										this.rta.setText("No cumple la regla 1: toda materia que pida regularidad debe estar regularizada");
										return;
									}
									else if(estado==1) {//el alumno esta aun cursando la materia correlativa?
										this.rta.setText("No cumple la regla 4: no puede estar cursando la materia correlativa");
										return;
									}
								}
								else if(condicion==2){//correlativa de aprobacion
									//el alumno no aprobo la materia?
									if(estado==0 || estado == 2 || estado == 4 || estado == 5) {
										//ya es la segunda correlativa de aprobacion que adeuda?
										if(cont==1) {
											//si, entonces se le niega la condicionalidad
											this.rta.setText("No cumple la regla 2: toda materia que pida ser aprobada debe estar aprobada" + "\n" + "a excepcion de una");
											return;
										}
										else {
											//no, se la dejamos pasar
											cont++;
										}
									}
									else if(estado==1) { //aun sigue cursando la correlatividad de aprobacion?
										this.rta.setText("No cumple la regla 4: no puede estar cursando la materia");
										return;
									}
								}
						}
							
					}
						
						
				
					//si no se incumple ninguna regla en el proceso, le doy la cursada condicional
					this.rta.setText("No incumple con ninguna regla, se le da autorizacion de cursar regular la materia\n" + listM.devolverNombreMateria(posMateria+1));
					materiaABuscar.setEstadoCurricular(1);
			}
			catch(Exception ex) {
			    JOptionPane.showMessageDialog(this, "Error: " + ex.getMessage() + " - " + ex.getClass().getName());
			}
			
		});
		
		
		
		
	}

}
