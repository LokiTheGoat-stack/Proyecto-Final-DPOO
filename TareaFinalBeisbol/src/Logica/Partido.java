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
	//pubic void Partido ();\\
	//public void ResolverPartido();\\
	
}
