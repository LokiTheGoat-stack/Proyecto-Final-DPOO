package Logica;
import java.util.ArrayList;

public abstract class Jugador extends Pelotero {
	private ArrayList <String> lesiones= new ArrayList<String>();
    private  ArrayList <String> errores= new ArrayList<String>();
    private String posicion;
    private int vecesAlBate;
    private int hits;
    private int homeRuns;
    
    /* metodos 
     * public float getPromedioBateo();
     * public void addLesion(String);
     * public void removeLesion(int);
     */
}
