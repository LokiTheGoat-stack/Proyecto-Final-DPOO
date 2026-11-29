package Logica;

public class Lanzador extends Jugador {
	private int entradasLanzadas;
	private int carrerasPermitidas;
	private float promedioCarrerasLimpias;
	
	//definicion del constructor
	public Lanzador(String id, String nombre, int numero, int aniosEnEquipo, String posicion, int vecesAlBate, int hits, int homeRuns, int entradasLanzadas, int carrerasPermitidas, float promedioCarrerasLimpias) {
	    super(id, nombre, numero, aniosEnEquipo, posicion, vecesAlBate, hits, homeRuns);
	    setEntradasLanzadas(entradasLanzadas);
	    setCarrerasPermitidas(carrerasPermitidas);
	    setPromedioCarrerasLimpias(promedioCarrerasLimpias);

	}
	    //defincion de getters y setters
	    public int getEntradasLanzadas() {
	        return entradasLanzadas;
	    }
	    public void setEntradasLanzadas(int entradasLanzadas) {
	        //la cantidad de lanzamientos tiene que estar entre 0 y 200//
	    	if(entradasLanzadas<0 || entradasLanzadas>200)
	    		throw new IllegalArgumentException("La cantidad de lanzamientos debe ser positiva e inferior a 201");
	    }
	    public int getCarrerasPermitidas() {
	        return carrerasPermitidas;
	    }

	    public void setCarrerasPermitidas(int carrerasPermitidas) {
	        //las carreras permitidas son no negativas menores a 300
	    	if(carrerasPermitidas<0 || carrerasPermitidas>300)
	    		throw new IllegalArgumentException("La cantidad de carreras permitivas debe de estar entre 0 y 300");
	    }
	    public float getPromedioCarrerasLimpias() {
	        return promedioCarrerasLimpias;
	    }
	    public void setPromedioCarrerasLimpias(float promedioCarrerasLimpias) {
	        //validar y asignar
	    }


}
