package Logica;

import java.util.ArrayList;
import java.util.Date;

public class SerieNacional {
    
	private int faseActiva;
	private ArrayList<Equipo> equipos;
	private ArrayList<Fase> fases;
	private ArrayList<Estadio> estadios;
	private ArrayList<Partido> partidos;
	
	//difinicion del constructor
	public SerieNacional() {
	    this.faseActiva = 0;
	    this.equipos = new ArrayList<Equipo>();
	    this.fases = new ArrayList<Fase>();
	    fases.add(new Fase("Primera Fase", new Date(), new Date(), 16));
	    fases.add(new Fase("Cuartos de Final", new Date(), new Date(), 8));
	    fases.add(new Fase("Semifinal", new Date(), new Date(), 4));
	    fases.add(new Fase("Final", new Date(), new Date(), 2));
	    
	    this.estadios = new ArrayList<Estadio>();
	    this.partidos = new ArrayList<Partido>();
	}
	
	//definicion de getters y setters
	public void addEquipo(Equipo x){
		this.equipos.add(x);
	}
	
	public void addEstadio(Estadio x){
		this.estadios.add(x);
	}
	
	public void Partido(Partido x){
		this.partidos.add(x);
	}
	
	public ArrayList<Equipo> getEquipos(){
		return this.equipos;
	}
	
	public Equipo getEquipo(int i){
		return this.equipos.get(i);
	}
	
	public ArrayList<Estadio> getEstadios(){
		return this.estadios;
	}
	
	//public Equipo getMejorEquipo;\\
}
