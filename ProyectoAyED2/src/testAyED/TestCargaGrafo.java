package testAyED;
import contenedoresAyED.Historial;
import contenedoresAyED.ListaAlumnos;
import contenedoresAyED.ListaMaterias;
import grafoDirigido.GrafoDirigido;
import pruebaInterfaz.MiFrame;


public class TestCargaGrafo {

	public static void main(String[] args) {
		
		ListaMaterias listm = new ListaMaterias();
		listm.cargarListaTXT();
        ListaAlumnos list = new ListaAlumnos();
        list.CargaListaAlumnos();
        GrafoDirigido grafito = new GrafoDirigido(listm.tamanio());
        grafito.cargarGrafo();
        MiFrame ab = new MiFrame(list, listm, grafito);
		ab.setVisible(true);
		
	}

}
   