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
	
	//AGREGAR EL ESTADIO!!!!!!!!!!//
	
	//definicion de los metodos implementados en la interface "Identificador"//
		 public String getId(){
			return id;
		}
		 public void setId(String id){
			
		}
		 
	//definnicion del constructor
	public Partido(String id, Equipo visitante, Equipo local, Date fecha, Estadio estadio, Fase fase) {
		setFecha(fecha);
	    setCantAudiencia(cantAudiencia);
	   
	}
		//AGREGAR LOS HASMAP!!!!!!!!!//
		
	    /* Clave 1 = visitante, clave 2 = home club (confirmar con el diagrama)
	    this.equipos = new HashMap<>();
	    this.equipos.put(1, visitante);
	    this.equipos.put(2, local);
	    this.carreras = new HashMap<>();
	    this.carreras.put(1, 0);
	    this.carreras.put(2, 0);
	    this.cantAudiencia = 0;
	    this.terminado = false;
	    */
	

	//definicion de getters y setters

	//Aqui iria la estructura del HsshMap "equipos"(get y set)
	

	public Date getFecha() {
	    return fecha;
	}
	public void setFecha(Date fecha) {
	    // validar y asignar
	}
	//Aqui iria la estructura del HashMap "carreras"(get y set)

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
	
	/*public Estadio getEstadio() {
	    return estadio;
	}
	public void setEstadio(Estadio estadio) {
	    // validar y asignar
	}
	public Fase getFase() {
	    return fase;
	}
	public void setFase(Fase fase) {
	    // validar y asignar
	}*/
	
	//pubic void Partido ();\\
	//public void ResolverPartido();\\
	
}
