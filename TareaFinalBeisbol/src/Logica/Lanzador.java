package Logica;

public class Lanzador extends Jugador {
	private int entradasLanzadas;
	private int carrerasPermitidas;
	private int carrerasLimpias;
	//definicion del constructor
	public Lanzador(String id, String nombre, int numero, int aniosEnEquipo, String posicion, int vecesAlBate, int hits, int homeRuns, int entradasLanzadas, int carrerasPermitidas,int carrrerasLimpias) {
		super(id, nombre, numero, aniosEnEquipo, posicion, vecesAlBate, hits, homeRuns);
		setEntradasLanzadas(entradasLanzadas);
		setCarrerasPermitidas(carrerasPermitidas);
		setCarrerasLimpias(carrerasLimpias);

	}
	//defincion de getters y setters
	public int getEntradasLanzadas() {
		return entradasLanzadas;
	}
	public void setEntradasLanzadas(int entradasLanzadas) {
		//la cantidad de lanzamientos tiene que estar entre 0 y 200//
		if(entradasLanzadas<0 || entradasLanzadas>200)
			throw new IllegalArgumentException("La cantidad de lanzamientos debe ser positiva e inferior a 201");
		this.entradasLanzadas=entradasLanzadas;
	}
	public int getCarrerasPermitidas() {
		return carrerasPermitidas;
	}

	public void setCarrerasPermitidas(int carrerasPermitidas) {
		//las carreras permitidas son no negativas menores a 300
		if(carrerasPermitidas<0 || carrerasPermitidas>300)
			throw new IllegalArgumentException("La cantidad de carreras permitivas debe de estar entre 0 y 300");
		this.carrerasPermitidas=carrerasPermitidas;
	}
	public void setCarrerasLimpias(int carrerasLimpias){
		if(carrerasLimpias<0 || carrerasLimpias>carrerasPermitidas)
			throw new IllegalArgumentException("La cantidad de carreas limpias del lanzador no puede ser negativa ni exceder la cantidad de carreras permitidas");
		this.carrerasLimpias=carrerasLimpias;
	}
	public float getPromedioCarrerasLimpias() {

		return ((float)carrerasLimpias*9)/entradasLanzadas;
	}



}
