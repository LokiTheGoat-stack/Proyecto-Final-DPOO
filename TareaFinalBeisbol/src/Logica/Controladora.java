package Logica;

public class Controladora {

	public static SerieNacional serie;

	public static void inicializarDatos(){

		serie = new SerieNacional();

		for (Equipo equipo : Inicializacion.crearEquipos()){
			serie.addEquipo(equipo);
		}
		
		for (Estadio estadio: Inicializacion.crearEstadios()){
			serie.addEstadio(estadio);
		}
		
		serie.getFaseActual().inicializarPartidos();
		
	}
}
