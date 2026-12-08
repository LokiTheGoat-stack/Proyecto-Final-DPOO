package Logica;

public class Controladora {

	public static SerieNacional serie;

	public static void inicializarDatos(){

		serie = new SerieNacional();

		for (Equipo equipo : Inicializacion.crearEquipos()){
			serie.addEquipo(equipo);
		}
		
		/*Equipo equipo1 = new Equipo("010100", "Industriales", "La Habana", 0, 0, "Leon", "Azul", "Juan");
		Lanzador lanzador1 = new Lanzador("10010", "Gonzalo" , 13, 10, "pitcher", 10, 5, 3, 2, 4, 1);
		lanzador1.addLesion("Fractura en el brazo");
		Lanzador lanzador2 = new Lanzador("10110", "Pedro" , 2, 7, "pitcher", 11, 3, 4, 1, 5, 2);
		Lanzador lanzador3 = new Lanzador("12410", "Jose" , 9, 7, "pitcher", 7, 2, 7, 2, 3, 1);
		lanzador3.addLesion("Fractura en la cadera");

		equipo1.addIntegrante(lanzador1);
		equipo1.addIntegrante(lanzador2);
		equipo1.addIntegrante(lanzador3);
		serie.addEquipo(equipo1);

		Equipo equipo2 = new Equipo("010110", "Matanzas", "Matanzas", 0, 0, "Huracan", "Rojo", "Pedro");
		serie.addEquipo(equipo2);
		 */
	}
}
