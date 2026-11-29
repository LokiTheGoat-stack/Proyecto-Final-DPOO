package Logica;
import java.util.ArrayList;
public class Equipo implements Identificador{
	
	private ArrayList<Pelotero> peloteros=new ArrayList<Pelotero>();
    private String id;
	private String nombre;
	private String provincia;
	private int campeonatosParticipados;
	private int campeonatosGanados;
	private String mascota;
    private String color;
	private String ditector;
	private int puntos;
	private boolean estaActivo;
	
	//definicion de los metodos implementados en la interface "Identificador"//
	 public String getId(){
			return id;
		}
		 public void setId(String id){
			
		}
	
	/*metodos 
	public ArrayList<Bateador> getMejorBateador();
	public ArrayList<Jugador>  getLesionados();
	public ArrayList<Jugador>  getJugadorMasErrores;
	 * 
	 */
}
