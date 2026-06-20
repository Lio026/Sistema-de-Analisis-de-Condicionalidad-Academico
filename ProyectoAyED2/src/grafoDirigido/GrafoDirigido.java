package grafoDirigido;
import java.io.*;


import contenedoresAyED.ListaMaterias;




public class GrafoDirigido extends AbsGrafoD{
	public GrafoDirigido(int ordenGrafo){
		super(ordenGrafo);
	}
	
	//esto es para devolver el valor de la matriz en la posicion [i][j]
	public double devolver(int i, int j) {
		return (double)this.matrizCosto.devolver(i, j);
	}
	
	//esto es para cargar el grafo a partir de un txt
	public void cargarGrafo() {
		//leo el archivo de grafo.txt
	    try (BufferedReader br = new BufferedReader(new FileReader("recursos/grafo.txt"))) {
	        String linea;
	        int i = 0; // fila actual
	        //leo todo el grafo hasta que llegue a la ultima linea y al orden del grafo
	        while ((linea = br.readLine()) != null && i < getOrden()) {
	        	//esto es para dividir los datos de la linea actual en un array, segun el simbolo ","
	            String[] partes = linea.split(",");
	            //esto es para las columnas
	            for (int j = 0; j < getOrden(); j++) {
	                if (i == j) { //ignoro toda la diagonal principal
	                    this.matrizCosto.actualizar(1000000.0, i, j);
	                } else {
	                	//obtengo el j-esimo valor de la fila i (el 1,-1 o 2) 
	                    double costo = Double.valueOf(partes[j]);
	                    //si es -1 es que no hay conexion
	                    if (costo == -1) {
	                        this.matrizCosto.actualizar(1000000.0, i, j);
	                    } else {
	                    	//si hay conexion
	                        this.matrizCosto.actualizar(costo, i, j);
	                    }
	                }
	            }
	            i++; // avanzar a la siguiente fila de la matriz
	        }

	    } catch (IOException e) {
	        System.out.println("Error: " + e);
	    }
	    }
	
		//funcion para mostrar el camino mas corto entre dos materias
	    public String caminoM(int partida, int llegada, ListaMaterias materia) {
	    int ini,fin;
	    int currCost;
	    
	    //aca se le manda partida-1 por que los ids de las materias son menores al indice de las naterias en el grafo
	    muestraDijkstra(partida - 1);
	    // Se obtiene el antecesor inmediato del destino según listaCamino (también ajustado a base 0 con llegada - 1)
	    ini = (int) this.listaCamino.devolver(llegada - 1);
	    fin = llegada - 1;
	    // Se inicia el camino visual con el nombre de la materia destino
	    String caminoVisual = materia.devolverNombreMateria(llegada);
	  
	    //Recorre listaCamino hacia atrás desde el destino hasta el origen.
	    // El valor -1 indica que se llegó al vértice origen (fin de cadena).
		while (ini != -1) {
			currCost = ((Double)this.matrizCosto.devolver(ini, fin)).intValue();//saco el double y lo convierte en int
			String estado = EstadoReal(currCost); //aca solo obtengo si es una condicion de regular o aprobado dependiendo del valor
			/**
			 * Prepende el nombre de la materia y su acción requerida al camino visual
	         * Se suma 1 a ini para convertir el índice base 0 al ID base 1 de la materia
			 */
			caminoVisual = estado + " " + materia.devolverNombreMateria(ini+1) + " -> " + caminoVisual;
			 // Avanza hacia atrás: el nodo actual pasa a ser fin, y su antecesor pasa a ser ini
	        fin = ini;
			ini=(int)this.listaCamino.devolver(ini);
		}
		return caminoVisual;
	}
	    
	    //esto solo es para mostrar la condicion de aprobar o regularizar en vez de un numero
	    private String EstadoReal(int Estado) {
	    	String estado;
	    	if (Estado == 1) {
	    		estado = "Aprobar";
	    	}
	    	else {
	    		estado = "Regularizar";
	    	}
	    	return estado;
	    }

		
	    }

