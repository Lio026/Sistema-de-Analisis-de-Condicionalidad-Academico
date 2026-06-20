package pruebaInterfaz;




import javax.swing.JPanel;

import contenedoresAyED.ListaMaterias;
import grafoDirigido.GrafoDirigido;

import java.awt.BasicStroke;
import java.awt.Color;
import java.awt.Font;
import java.awt.FontMetrics;
import java.awt.Graphics;
import java.awt.Graphics2D;
import java.awt.Point;
import java.awt.RenderingHints;
public class DibujoGrafo extends JPanel{
	/**
	 * 
	 */
	private static final long serialVersionUID = 1L;
	private GrafoDirigido matriz;
	private ListaMaterias lista;
	private int radio = 30;
	
	
	public DibujoGrafo(GrafoDirigido matriz, ListaMaterias lista) {
	    this.matriz = matriz;
	    this.lista = lista;
	}
	
	
	public void paintComponent(Graphics g) {
		super.paintComponent(g);  // esto es para redibujar en caso de cambios
		Graphics2D g2 = (Graphics2D)g; // amplio las funciones de graphics para cambiar cosas como grosor, formas,etc.
		
		//suavizar dibujos
	    g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
	    
	    int n = matriz.getOrden();
	    
	    //se calcula el centro de la ventana para mostrar un grafo circular
	    int centroX=getWidth()/2;
	    int centroY=getHeight()/2;
	    int radioLayout = Math.min(getWidth(), getHeight()) / 2 - 60;
	    
	    //Point es un par ordenado para representar coordenadas, el array es un grupo de puntos geometricos
	    Point[] posiciones = new Point[n];
	    
	    for (int i = 0; i < n; i++) {
            // Divide el círculo completo (2*PI = 360°) en n partes iguales para los i nodos
	    	
            double angulo = 2 * Math.PI * i / n;

            /*el Math.cos(angulo) y Math.sen(angulo) te dan el desplazamiento en X y en Y a partir del centro
            *deacuerdo con el sentido de la linea
            *multiplicarlos por radioLayout es para que ese punto este ahora en el borde del circulo imaginario
            *sumarles centroX y centroY solo es para que se vean en el panel
            */
            posiciones[i] = new Point(
                (int)(centroX + radioLayout * Math.cos(angulo)),
                (int)(centroY + radioLayout * Math.sin(angulo))
            );
        }
	    //aca dice que todo lo que se dibuje despues se hara con un grosor de 2pixeles
	    g2.setStroke(new BasicStroke(2));
	    
	    //recorro la matriz
	    for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                
            	//solo dibujo las aristas que si tengan conexion
                if ((double)this.matriz.devolver(i, j) != 1000000.0) {
                    
                	//dibujo la arista desde el nodo i al nodo j con peso (int)this.matriz.Peso(i, j)
                    dibujarFlecha(g2, posiciones[i], posiciones[j], (int)this.matriz.devolver(i, j));
                    
                }
            }
        }
	    
	    //aca dibujo los nodos
	    for (int i = 0; i < n; i++) {
            Point p = posiciones[i];
            
            //dibujo un ovalo azul
            g2.setColor(new Color(70, 130, 180));
            /*p.x - radio y p.y - radio me devuelven la esquina superior izquierda de
             * un cuadrado invisible que va a limitar el ovalo, el primer radio*2 es para el largo
             * y el segundo radio*2 es para el alto del cuadrado invisible
             */
            g2.fillOval(p.x - radio, p.y - radio, radio * 2, radio * 2);

            // borde blanco del círculo
            g2.setColor(Color.WHITE);
            //dibuja el ovalo con un grosor de 2pixeles
            g2.setStroke(new BasicStroke(2));
            //esto es para dibujar ahora el ovalo, teniendo en cuenta que este dentro del cuadrado invisible
            g2.drawOval(p.x - radio, p.y - radio, radio * 2, radio * 2);

            // etiqueta del nodo centrado dentro del círculo
            g2.setColor(Color.WHITE);
            g2.setFont(new Font("Arial", Font.BOLD, 16));

            // FontMetrics permite medir el tamaño del texto en píxeles
            FontMetrics fm = g2.getFontMetrics();

            //agrego la etiqueta centrada al nodo
            g2.drawString(this.lista.devolverNombreMateria(i+1),
                p.x - fm.stringWidth(this.lista.devolverNombreMateria(i+1)) / 2,
                p.y + fm.getAscent() / 2 - 2);
        }
	    
	    
    
	}
	
	
	// aca se dibuja la arista
	 private void dibujarFlecha(Graphics2D g2, Point p1, Point p2, int peso) {
		 	
		 
		 	/*
		 	 * aca el atan2 es para calcular el angulo de la linea entre los 2 centros 
		 	 * p2.y - p1.y y p2.x-p1.x te dice cuanto te tenes que mover para llegar de un centro a otro
		 	 * para tener el sentido de la flecha que conectara a los 2 nodos
		 	 * */
	        double angulo = Math.atan2(p2.y - p1.y, p2.x - p1.x);

	        // Punto de inicio: borde del nodo origen
	        /*aca se calcula el desplazamiento horizontal y vertical desde el centro del nodo, siguiendo
	         * el sentido de la linea calculada anteriormente
	         * luego le sumo p1.x y p1/y para ir al borde del circulo del nodo
	         */
	        int x1 = (int)(p1.x + radio * Math.cos(angulo));
	        int y1 = (int)(p1.y + radio * Math.sin(angulo));

	        // Punto de fin: borde del nodo destino
	        // es lo mismo pero se hace la resta por que aca es el calculo pero para el nodo destino
	        int x2 = (int)(p2.x - radio * Math.cos(angulo));
	        int y2 = (int)(p2.y - radio * Math.sin(angulo));

	        // Dibuja la línea entre los bordes de los nodos
	        g2.setColor(Color.DARK_GRAY);
	        g2.drawLine(x1, y1, x2, y2);

	       //tamanio de la punta de la flecha de la arista
	        int tamFlecha = 12;
	        
	        /*
	         * x2 e y2 solo son para determinar en donde esta la punta de la flecha
	         * x2 - tamFlecha * Math.cos(angulo - 0.4) y y2 - tamFlecha * Math.sin(angulo - 0.4) es para dibujar el lado derecho de la flecha
	         * es como decirle que retroceda segun tamFlecha, pero angulo - 0.4 y angulo + 0.4 hacen que se desvie un poco
	         * x2 - tamFlecha * Math.cos(angulo + 0.4) y y2 - tamFlecha * Math.sin(angulo + 0.4) hacen lo mismo pero del lado izquierdo
	         * */
	        int[] xFlecha = {
	            x2,                                                     
	            (int)(x2 - tamFlecha * Math.cos(angulo - 0.4)),         
	            (int)(x2 - tamFlecha * Math.cos(angulo + 0.4))          
	        };
	        int[] yFlecha = {
	            y2,
	            (int)(y2 - tamFlecha * Math.sin(angulo - 0.4)),
	            (int)(y2 - tamFlecha * Math.sin(angulo + 0.4))
	        };
	        
	        //esto es para dibujar el triangulo que es la punta de la flecha 
	        g2.fillPolygon(xFlecha, yFlecha, 3);
	        
	        // Dibuja el peso de la arista en el punto medio de la línea
	        int midX = (x1 + x2) / 2;
	        int midY = (y1 + y2) / 2;
	        g2.setColor(Color.RED);
	        g2.setFont(new Font("Arial", Font.BOLD, 12));
	        g2.drawString(String.valueOf(peso), midX + 5, midY - 5);
	    }

}
