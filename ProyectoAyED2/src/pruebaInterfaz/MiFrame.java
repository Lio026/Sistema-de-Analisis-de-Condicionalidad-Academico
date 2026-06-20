package pruebaInterfaz;

import java.awt.*;


import javax.swing.*;

import contenedoresAyED.ListaAlumnos;
import contenedoresAyED.ListaMaterias;
import correlativa.VentanaCondicionalidad;
import correlativa.VentanaDeCarga;
import correlativa.VentanaDijkstra;
import correlativa.VentanaMateria;
import entidades.Alumno;
import grafoDirigido.GrafoDirigido;

public class MiFrame extends JFrame{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private JLabel etiqueta, etiqueta2;
	private Container contenedor;
	private JPanel panelBotones;
	private JPanel panelDatos;
	private JButton boton1, boton2, boton3, boton4;
	
	//aca se arma la ventana principal
	public MiFrame(ListaAlumnos a, ListaMaterias b, GrafoDirigido g) {
		setTitle("App para dar condicionalidad");
		setSize(400, 300);
		setDefaultCloseOperation(EXIT_ON_CLOSE);
		this.contenedor = getContentPane();
		 this.contenedor.setLayout(new BorderLayout());
		armarPanelDatos(a, b);
		armarPanelBotones(a,b,g);
		setVisible(true);
	}
	//esto se usa por que si se cargan mas alumnos, automaticamente actualiza todo, eliminando lo creado y reconstruyendo todo
	public void refrescarPanel(ListaAlumnos a, ListaMaterias b, GrafoDirigido g) {
	    this.contenedor.removeAll();// remueve el scroll viejo
	    armarPanelDatos(a, b);
	    armarPanelBotones(a,b,g);
	    this.contenedor.revalidate(); // le dice a Swing que redibuje todo
	    this.contenedor.repaint();
	}
	//aca construyo una lista de botones por cada alumno segun la lista de alumnos
	public void armarPanelDatos(ListaAlumnos a, ListaMaterias b) {
		this.panelDatos = new JPanel();
		panelDatos.setLayout(new GridLayout(a.tamanio(), 1, 5, 5));  
		this.etiqueta2 = new JLabel("Lista de alumnos");
		int i=0;
		while(i!=a.tamanio()) {
			Alumno aux = (Alumno)a.devolver(i);
			
			JButton alumno = new JButton(aux.getNombre());
			//esto lo que hace es que si presiono el boton de un alumno, entonces abre una ventana con su historial academico
			alumno.addActionListener(e->new VentanaMateria(aux, b));
			
			this.panelDatos.add(alumno);
			i++;
		}
		
		JScrollPane scroll = new JScrollPane(panelDatos);
		this.contenedor.add(this.etiqueta2, BorderLayout.NORTH);
		this.contenedor.add(scroll, BorderLayout.CENTER);
	}
	
	//esto crea el panel inferior de los 4 botones 
	public void armarPanelBotones(ListaAlumnos a, ListaMaterias b, GrafoDirigido g) {
		this.panelBotones = new JPanel();
		this.etiqueta = new JLabel("");
		this.boton1 = new JButton("Cargar Alumnos");
		this.boton2 = new JButton("Mostrar Grafo");
		this.boton3 = new JButton("Mostrar camino mas corto");
		this.boton4 = new JButton("Dar Condicionalidad");
		
		//esto crea la ventana para cargar alumnos
		this.boton1.addActionListener(e-> new VentanaDeCarga(a,b,this, g));
		
		//esto crea la ventana con el grafo dirigido
		this.boton2.addActionListener(e-> {
			JFrame frame = new JFrame("Plan de Estudios");
		    frame.setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE); // cierra solo esta ventana, no toda la app
		    frame.setSize(1000, 1000);
		    frame.add(new DibujoGrafo(g, b)); // el JPanel con el grafo
		    frame.setVisible(true);
		});
		//aca se crea la ventana para el camino minimo entre materias
		this.boton3.addActionListener(e-> new VentanaDijkstra(b,g));
		//aca es para el tramite de condicionalidad
		this.boton4.addActionListener(e-> new VentanaCondicionalidad(a,g,b));
		
		
		this.panelBotones.add(this.etiqueta);
		this.panelBotones.add(this.boton1);
		this.panelBotones.add(this.boton2);
		this.panelBotones.add(this.boton3);
		this.panelBotones.add(this.boton4);
		
		
		this.contenedor.add(this.panelBotones, BorderLayout.SOUTH);
	}
	
	
		
		
	}

