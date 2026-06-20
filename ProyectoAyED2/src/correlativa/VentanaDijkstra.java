package correlativa;

import java.awt.*;

import javax.swing.*;


import contenedoresAyED.ListaMaterias;
import grafoDirigido.GrafoDirigido;

public class VentanaDijkstra extends JFrame{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private ListaMaterias list;
	private GrafoDirigido grafo;
	private Container contenedor;
	private JTextField campo1, campo2;
	private JTextArea rta;
	private JButton confirmar;
	private JPanel panelDatos;
	private JLabel texto1, texto2, texto3;
	public VentanaDijkstra(ListaMaterias a, GrafoDirigido d) {
		setTitle("App para correlativas");
		setSize(1000, 1000);
		setDefaultCloseOperation(DISPOSE_ON_CLOSE);
		this.contenedor = getContentPane();
		this.contenedor.setLayout(new BorderLayout());
		this.list=a;
		this.grafo=d;
		armarPanelDatos();
		setVisible(true);
	}
	//aca se crea el panel para la funcion del camino minimo
	private void armarPanelDatos() {
		this.campo1=new JTextField();
		this.campo2=new JTextField();
		this.texto1 = new JLabel("  Ingrese materia origen:");
		this.texto2 = new JLabel("  Ingrese materia destino:");
		this.texto3 = new JLabel("  Resultado:");
		this.rta=new JTextArea(50, 100);
		this.rta.setEditable(false);
		this.confirmar = new JButton("Confirmar");
		confirmar.setSize(new Dimension(50,50));
		this.panelDatos = new JPanel(new GridLayout(3, 2)); // solo 3 filas ahora

		this.panelDatos.add(texto1);
		this.panelDatos.add(campo1);
		this.panelDatos.add(texto2);
		this.panelDatos.add(campo2);
		this.panelDatos.add(texto3);
		this.panelDatos.add(rta);

		JPanel panelBoton = new JPanel(); // FlowLayout por defecto
		panelBoton.add(confirmar);        // el botón respeta su tamaño natural

		this.contenedor.add(panelDatos, BorderLayout.CENTER);
		this.contenedor.add(panelBoton, BorderLayout.SOUTH);
		
		//funcion del boton para confirmar
		this.confirmar.addActionListener(e->{
			String partida = campo1.getText();
			String llegada = campo2.getText();
			
			if(partida.isEmpty() || llegada.isEmpty()) {
				JOptionPane.showMessageDialog(this, "Por favor, completa ambos espacios de texto...");
				return;
			}
		
			try{
				//aca creo Materias para buscarlas luego en la lista de materias
				Materias aux1 = new Materias(0, partida, null);
				Materias aux2 = new Materias(0, llegada, null);
				
				//busco esas materias en la lista de naterias
				Materias materia1 = (Materias) list.devolver(list.buscar(aux1));
				Materias materia2 = (Materias) list.devolver(list.buscar(aux2));
				
				//una vez encontradas, solo obtengo sus ids
				int id1 = materia1.getCodigo();
				int id2 = materia2.getCodigo();
				
				//les envio a la funcion de dijkstra sus ids
				rta.setText(this.grafo.caminoM(id1, id2, this.list));
			}
			catch(Exception ex) {
			    JOptionPane.showMessageDialog(this, ex.getClass().getName() + ": " + ex.getMessage());
			}
		});
		
		
		
		
	}
}
