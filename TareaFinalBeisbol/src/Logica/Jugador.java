package Logica;
import java.util.ArrayList;

public abstract class Jugador extends Pelotero {
	private ArrayList <String> lesiones= new ArrayList<String>();
	private  ArrayList <String> errores= new ArrayList<String>();
	private String posicion;
	private int vecesAlBate;
	private int hits;
	private int homeRuns;


	//constructor
	public Jugador(String id, String nombre, int numero, int aniosEnEquipo, String posicion, int vecesAlBate, int hits, int homeRuns) {
		super(id, nombre, numero, aniosEnEquipo);
		setPosicion(posicion);
		setVecesAlBate(vecesAlBate);
		setHits(hits);
		setHomeRuns(homeRuns);
	}

	//definicion de getters y setters
	public String getPosicion() {
		return posicion;
	}
	public void setPosicion(String posicion) {
		Validaciones.validarPalabras(posicion);
		this.posicion=posicion;
	}
	public int getVecesAlBate() {
		return vecesAlBate;
	}
	public void setVecesAlBate(int vecesAlBate) {
		if (vecesAlBate<0 || vecesAlBate >800)
			throw new IllegalArgumentException("El numero de veces que el jugador fue al bate no puede ser negativo ni superior a 800");
		this.vecesAlBate=vecesAlBate;
	}
	public int getHits() {
		return hits;
	}
	public void setHits(int hits) {
		if(hits<0 || hits>vecesAlBate)
			throw new IllegalArgumentException("La cantidad de hits no puede ser negativa ni superior a la cantidad de veces que el jugador fue al bate");
		this.hits=hits;
	}
	public int getHomeRuns() {
		return homeRuns;
	}
	public void setHomeRuns(int homeRuns) {
		if(homeRuns<0 || homeRuns>hits)
			throw new IllegalArgumentException("La cantidad de Home Runs no puede ser negativa ni superior a la cantidad de hits del jugador");
		this.homeRuns=homeRuns;
	}

	public ArrayList <String> getLesiones() {
		return lesiones;
	}
	public void addLesion(String lesion) {
		Validaciones.validarPalabras(lesion);
		this.lesiones.add(lesion);
	}

	public ArrayList<String> getErrores() {
		return errores;
	}
	public void addError(String error) {
		Validaciones.validarPalabras(error);
		this.errores.add(error);
	}
	public void removeLesion(int i){
		System.out.println("Removiendo lesion" + i);
		this.lesiones.remove(i);
	}
	public void removeError(int i){
		System.out.println("Removiendo error" + i);
		this.errores.remove(i);
	}
     public float getPromedioBateo(){
    	 
    	 return (float)hits/vecesAlBate*100;
     }
}
