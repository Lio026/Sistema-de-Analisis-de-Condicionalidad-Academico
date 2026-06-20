package correlativa;


import java.awt.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;


import javax.swing.*;
import javax.swing.filechooser.*;

import contenedoresAyED.ListaAlumnos;
import contenedoresAyED.ListaMaterias;
import grafoDirigido.GrafoDirigido;
import pruebaInterfaz.MiFrame;

public class VentanaDeCarga extends JFrame {

	/**
	 * 
	 */
	 private static final long serialVersionUID = 1L;
	 private JPanel panelBotones;
	 private JLabel estadoAlumnos, estadoHistorial;
	 private Container contenedor;
	 private JButton botonCarga, botonAlumnos, botonConfirmar;
	 private JFileChooser selector1, selector2;
	 private File archivo;
	 private File[] archivosHistoriales;
	 private BufferedReader lector;
	 private BufferedWriter escritor;
	 private MiFrame ventanaPrincipal;
	 private ListaMaterias listaMaterias;
	 private ListaAlumnos listaAlumnos;
	 private GrafoDirigido g;
	 //aca se crea la ventana para cargar alumnos a la lista
	 public VentanaDeCarga(ListaAlumnos a, ListaMaterias b, MiFrame principal, GrafoDirigido g) {
		 setTitle("Cargar alumnos");
		 setSize(200, 200);
		 setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
		 setLayout(new BorderLayout());
		 this.contenedor = getContentPane();
		 this.contenedor.setLayout(new BorderLayout());
		 this.listaAlumnos = a;
	     this.listaMaterias = b;
	     this.ventanaPrincipal = principal;
	     this.g=g;
		 armarPanelCarga(a);
		 setVisible(true);
	 }

	 //se arma el panel principal con los espacios para cargar alumnos y historiales y los botones 
	 public void armarPanelCarga(ListaAlumnos a) {
		 this.panelBotones = new JPanel(new GridLayout(3, 2, 5, 5));
		 this.botonAlumnos = new JButton("Carga Alumnos");
		 this.botonAlumnos.addActionListener(e-> CargarAlumnos());
		 this.estadoAlumnos = new JLabel("Sin cargar");
		 this.botonCarga = new JButton("Cargar historiales");
		 this.botonCarga.addActionListener(e->CargarHistoriales());
		 this.estadoHistorial = new JLabel("Sin cargar");
		 this.botonConfirmar = new JButton("Confirmar");
		 this.botonConfirmar.addActionListener(e-> Confirmar(a,this.listaMaterias,this.g));
		 
		 //agrego todo al panel de botones, y agrego ese panel de botones al contenedor de la ventana principal
		 this.panelBotones.add(botonAlumnos);
		 this.panelBotones.add(estadoAlumnos);
		 this.panelBotones.add(botonCarga);
		 this.panelBotones.add(estadoHistorial);
		 this.panelBotones.add(botonConfirmar);
		 add(panelBotones, BorderLayout.CENTER);
		
	 }

	 //aca lo que hace es la recarga de la lista de alumnos
	 private void Confirmar(ListaAlumnos a, ListaMaterias list, GrafoDirigido g) {
		 	//es para controlar que el usuario haya seleccionado una lista de alumnos y n historiales
		  	if (this.archivo == null) {
		        JOptionPane.showMessageDialog(this, "Primero cargá el archivo de alumnos.", "Aviso", JOptionPane.WARNING_MESSAGE);
		    }
		  	else if (this.archivosHistoriales == null) {
		        JOptionPane.showMessageDialog(this, "Primero cargá los historiales.", "Aviso", JOptionPane.WARNING_MESSAGE);
		    }
		  	else {
		  	//vuelvo a cargar toda la lista de alumnos
		    this.listaAlumnos.CargaListaAlumnos();
		    //redibujo el panel de la lista de alumnos con sus datos correspondientes
		    this.ventanaPrincipal.refrescarPanel(this.listaAlumnos, this.listaMaterias, this.g);
		  	}
	 }

	 
	 private void CargarHistoriales() {
		 //todo esto es para que el usuario elija entre varios archivos .txt
		 this.selector2 = new JFileChooser();
		 //dice que tipo de archivos se mostraran a la hora de elegir
		 selector2.setFileFilter(new FileNameExtensionFilter("Archivos de texto", "txt"));
		 //esto es para permitir el cargar multiples archivos
		 selector2.setMultiSelectionEnabled(true);
		 
		 //esto es para saber si se eligieron archivos o no
		 int rta = selector2.showOpenDialog(this);
		 
		 //si el usuario efectivamente eligio archivos para cargar
		 if(rta == JFileChooser.APPROVE_OPTION) {
			 
			 //aca obtengo todos los archvos que selecciono el usuario
			 this.archivosHistoriales= selector2.getSelectedFiles();
			 int i=0;
			 //leo todos los archivos que el usuario cargo y los agrego a la carpeta de recursos
			 while(i<this.archivosHistoriales.length) {
				 copiarArchivoHistorial(archivosHistoriales[i], "recursos/" + archivosHistoriales[i].getName());
				 i++;
			 }
			 //digo que si se cargaron n cantidad de archivos
			 this.estadoHistorial.setText("✓ " + archivosHistoriales.length + "archivos cargados");
		 }
		
	}


	 private void CargarAlumnos() {
		 //esto es para que el usuario elija un archivo.txt
		 this.selector1 = new JFileChooser();
		 selector1.setFileFilter(new FileNameExtensionFilter("Archivos de texto", "txt"));
		 int rta = selector1.showOpenDialog(this);
		 
		 if(rta == JFileChooser.APPROVE_OPTION) {
			 //si el usuario realmente cargo un archivo txt...
			this.archivo= selector1.getSelectedFile();
			 copiarArchivo(archivo, "recursos/alumnos.txt");
			 this.estadoAlumnos.setText("✓ " + archivo.getName());
		 }
	 }

	 //esto lo que hace es el agregar el contenido del archivo que el usuario eligio al archivo "alumnos.txt"
	 private void copiarArchivo(File archivo, String string) {
		 try {
			 //busca la carpeta de recursos, y si no existe entonces la crea
			File carpeta = new File("recursos");
			if(!carpeta.exists()) {
				carpeta.mkdirs();
			}
			//esto lee el archivo elegido por el usuario
			this.lector = new BufferedReader(new FileReader(archivo));
	        this.escritor = new BufferedWriter(new FileWriter(string, true)); 
	        String linea;
	        //este while lo que hace es leer todo el archivo cargado y lo concatena al archivo ubicado en la ruta "string"
	        while ((linea = lector.readLine()) != null) {
	            escritor.write(linea);
	            escritor.newLine();
	        }

	        lector.close();
	        escritor.close(); 
		 }
		 catch(IOException e) {
			 JOptionPane.showMessageDialog(this, "Error al copiar el archivo: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		 }
	 }
	 
	 //esto lo que hara es guardar los archivos que eligio el usuario en la carpeta "destino"
	 private void copiarArchivoHistorial(File archivo, String destino) {
		    try {
		        File carpeta = new File("recursos");
		        if (!carpeta.exists()) {
		            carpeta.mkdirs();
		        }

		        File archivoDestino = new File(destino);

		        //si un historial ya existe, se lo omite
		        if (archivoDestino.exists()) {
		            System.out.println("Ya existe, omitiendo...");
		            return;
		        }

		        System.out.println("Copiando...");
		        // Lee el archivo de origen línea por línea y lo escribe en el destino
		        BufferedReader lector = new BufferedReader(new FileReader(archivo));
		        BufferedWriter escritor = new BufferedWriter(new FileWriter(destino));
		        String linea;
		        while ((linea = lector.readLine()) != null) {
		            escritor.write(linea);
		            escritor.newLine();
		        }
		        lector.close();
		        escritor.close();
		        System.out.println("Copiado con éxito.");

		    } catch (IOException e) {
		        JOptionPane.showMessageDialog(this, "Error al copiar el archivo: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
		    }
		}
}
