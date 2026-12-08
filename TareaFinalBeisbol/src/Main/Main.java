package Main;

import Interfaz.VentanaPrincipal;
import Logica.Controladora;
import Logica.SerieNacional;

public class Main {

	public static void main(String[] args) {
		
		Controladora.inicializarDatos();
		VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
		ventanaPrincipal.show();

	}

}
