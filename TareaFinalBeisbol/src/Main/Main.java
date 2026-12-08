package Main;

import Interfaz.VentanaPrincipal;
import Logica.Inicializadora;
import Logica.SerieNacional;

public class Main {

	public static void main(String[] args) {
		
		Inicializadora.inicializarDatos();
		VentanaPrincipal ventanaPrincipal = new VentanaPrincipal();
		ventanaPrincipal.show();

	}

}
