package contenedoresAyED;

public class MatrizGrafo extends MatrizArray{
	public MatrizGrafo(int Orden) {
		super(Orden, Orden);
	}
	
	public boolean estanConectados(int i, int j) {
		boolean rta  = false;
		if(i>=0 && i<getNroFilas() && j>=0 && j<getNroColumnas()) {
			if(this.matriz[i][j] !=null ) {
				rta=true;
			}
		}
		
		return rta;
	}
}
