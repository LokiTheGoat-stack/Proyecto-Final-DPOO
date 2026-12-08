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
/*aqui es donde el usuario introduce la cantidad de lesion y errores cometidos y se valida dicha informacion
  {      
      -Aqui se define la cantidad de lesiones que tiene el jugador
      -Se da una descripcion breve de cada lesion que tiene el jugador
      -Luego se aplica el mismo procedimiento pero con los errores
        
   }*/
   
        
    //definicion de getters y setters
       public String getPosicion() {
            return posicion;
        }
       public void setPosicion(String posicion) {
    	    Validaciones.validarString(posicion);
    	    this.posicion=posicion;
    	}
       public int getVecesAlBate() {
    	    return vecesAlBate;
    	}
       public void setVecesAlBate(int vecesAlBate) {
    	    this.vecesAlBate = vecesAlBate;
    	}
       public int getHits() {
    	    return hits;
    	}
       public void setHits(int hits) {
    	    this.hits = hits;
    	}
       public int getHomeRuns() {
    	    return homeRuns;
    	}
       public void setHomeRuns(int homeRuns) {
    	    this.homeRuns = homeRuns;
    	}
       
	   	public ArrayList <String> getLesiones() {
			return lesiones;
		}
		public void addLesion(String lesion) {
			Validaciones.validarString(lesion);
			this.lesiones.add(lesion);
		}
		
		public ArrayList<String> getErrores() {
		return errores;
	   }
		public void addError(String error) {
			 Validaciones.validarString(error);
			this.errores.add(error);
		}
    /* metodos 
     * public float getPromedioBateo();
     * public void addLesion(String);
     * public void removeLesion(int);
     */



}
