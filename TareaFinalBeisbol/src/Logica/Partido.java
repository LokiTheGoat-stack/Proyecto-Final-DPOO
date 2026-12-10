package Logica;
import java.time.LocalDate;
import java.util.Date;
import java.util.HashMap;

public class Partido implements Identificador {
	
	private String id;
	private HashMap <Integer,Equipo> equipos= new HashMap<Integer,Equipo>();
	private LocalDate fecha;
	private HashMap <Integer,Integer> carreras= new HashMap<Integer,Integer>();
	private Estadio estadio;
	private int cantAudiencia;
	private boolean terminado;
	
	//definicion de los metodos implementados en la interface "Identificador"//
	public String getId(){
		return id;
	}
	public void setId(String id){
		this.id = id;
	}
	//definnicion del constructor
	public Partido(String id, LocalDate fecha, Estadio estadio, int cantAudiencia, Equipo homeClub, Equipo visitante,Integer homeCarreras,Integer visitanteCarreras ,boolean terminado) {
		setId(id);
		agregarEquipos(homeClub ,visitante);
		setFecha(fecha);
		agregarCarreras(homeCarreras,visitanteCarreras);
		setCantAudiencia(cantAudiencia);
		setEstadio(estadio);
	}
	//definicion de getters y setters

	public LocalDate getFecha() {
	    return fecha;
	}
	public void setFecha(LocalDate fecha) {
	    // validar y asignar
		this.fecha = fecha;
	}

	public int getCantAudiencia() {
	    return cantAudiencia;
	}
	public void setCantAudiencia(int cantAudiencia) {
	    // validar y asignar
		this.cantAudiencia = cantAudiencia;
		
	}

	public boolean getTerminado() {
	    return terminado;
	}
	public void setTerminado(boolean terminado) {
	    if (carreras.get(0) != carreras.get(1)){
	    	this.terminado = terminado;
	    	if (terminado){
	    		if (this.carreras.get(0) > this.carreras.get(1)){
	    			this.equipos.get(0).setPuntos(this.equipos.get(0).getPuntos() + 1);
	    			System.out.println("gana el equipo 1");
	    		} else if (this.carreras.get(0) < this.carreras.get(1)) {
	    			this.equipos.get(1).setPuntos(this.equipos.get(1).getPuntos() + 1);
	    			System.out.println("gana el equipo 2");
	    		} else {
	    			throw new IllegalArgumentException("El partido " + this.id + " no puede acabar hasta tanto no sea desempatado");
	    		}
	    	}
	    }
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
	
	public void setEstadio(Estadio estadio){
		this.estadio = estadio;
	}
	
	public Estadio getEstadio(){
		return this.estadio;
	}
	
}
