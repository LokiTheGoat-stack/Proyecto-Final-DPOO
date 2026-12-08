package Logica;
import java.util.Date;
import java.util.HashMap;

public class Partido implements Identificador {
	
	private String id;
	private HashMap <Integer,Equipo> equipos= new HashMap<Integer,Equipo>();
	private Date fecha;
	private HashMap <Integer,Integer> carreras= new HashMap<Integer,Integer>();
	private int cantAudiencia;
	private boolean terminado;
	
	//definicion de los metodos implementados en la interface "Identificador"//
	public String getId(){
		return id;
	}
	public void setId(String id){
		
	}
	//definnicion del constructor
	public Partido(String id, Date fecha, int cantAudiencia, Equipo homeClub, Equipo visitante,Integer homeCarreras,Integer visitanteCarreras ,boolean terminado) {
		setId(id);
		agregarEquipos(homeClub ,visitante);
		setFecha(fecha);
		agregarCarreras(homeCarreras,visitanteCarreras);
		setCantAudiencia(cantAudiencia);
	}
	//definicion de getters y setters

	public Date getFecha() {
	    return fecha;
	}
	public void setFecha(Date fecha) {
	    // validar y asignar
	}

	public int getCantAudiencia() {
	    return cantAudiencia;
	}
	public void setCantAudiencia(int cantAudiencia) {
	    // validar y asignar
		
	}

	public boolean getTerminado() {
	    return terminado;
	}
	public void setTerminado(boolean terminado) {
	    // validar y asignar
	}

	public void resolverPartido (){
		
	}
	
	public void agregarEquipos(Equipo homeClub, Equipo visitante) {//agrega los equipos para resolver el partido
		
		equipos.put(0, homeClub);   //0 es el home club y 1 el equipo visitante
		equipos.put(1,visitante);
		
	}
	
	public HashMap<Integer, Equipo> getEquipos(){
		return equipos;
	}
	
	public void agregarCarreras(Integer homeCarreras,Integer visitanteCarreras) {//agrega los equipos para resolver el partido
		
		carreras.put(0, homeCarreras);   //0 es el home club y 1 el equipo visitante
		carreras.put(1,visitanteCarreras);
		
	}
	
	public HashMap<Integer, Integer> getCarreras(){
		return carreras;
	}
	
}
