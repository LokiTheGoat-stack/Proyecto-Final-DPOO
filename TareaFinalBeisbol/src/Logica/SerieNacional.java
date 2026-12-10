package Logica;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;

public class SerieNacional {
    
	private int faseActiva;
	private ArrayList<Equipo> equipos;
	private ArrayList<Fase> fases;
	private ArrayList<Estadio> estadios;
	
	//difinicion del constructor
	public SerieNacional() {
	    this.faseActiva = 0;
	    this.equipos = new ArrayList<Equipo>();
	    this.fases = new ArrayList<Fase>();
	    LocalDate fecha = LocalDate.now();
	    fases.add(new Fase("Temporada Regular", fecha, fecha.plusDays(120), 16));
	    fecha = fecha.plusDays(120);
	    fases.add(new Fase("Cuartos de Final", fecha, fecha.plusDays(12), 8));
	    fecha = fecha.plusDays(12);
	    fases.add(new Fase("Semifinales", fecha, fecha.plusDays(6), 4));
	    fecha = fecha.plusDays(6);
	    fases.add(new Fase("Final", fecha, fecha.plusDays(3), 2));
	    
	    this.estadios = new ArrayList<Estadio>();
	}
	
	//definicion de getters y setters
	public void addEquipo(Equipo x){
		this.equipos.add(x);
	}
	
	public void addEstadio(Estadio x){
		this.estadios.add(x);
	}
	
	public ArrayList<Equipo> getEquipos(){
		return this.equipos;
	}
	
	public ArrayList<Equipo> getEquiposActivos(){
		ArrayList<Equipo> activos = new ArrayList<Equipo>();
		for (Equipo equipo : equipos){
			if (equipo.getEstaActivo()){
				activos.add(equipo);
			}
		}
		return activos;
	}
	
	public Equipo getEquipo(int i){
		return this.equipos.get(i);
	}
	
	public ArrayList<Estadio> getEstadios(){
		return this.estadios;
	}
	
	public Fase getFaseActual(){
		return this.fases.get(this.faseActiva);
	}
	
	public Equipo getPeorEquipo(){
		Equipo peor = this.getEquiposActivos().get(0);
		int menosPuntos = 16;
		for (Equipo equipo : this.getEquiposActivos()){
			if (equipo.getPuntos() < menosPuntos){
				peor = equipo; 
			}
		}
		return peor;
	}
	
	public void pasarDeFase(){
		if (this.faseActiva < 3){
			boolean listo = true;
			for (Partido partido : this.getFaseActual().getPartidos()){
				if (partido.getTerminado() == false){
					listo = false;
				}
			}
			
			if(listo){
				this.faseActiva++;
				for (int i = 0; i < this.getFaseActual().getCantEquipos(); i++){
					this.getPeorEquipo().desactivar();
				}
			} else{
				throw new IllegalArgumentException("Falta al menos un partido por terminar en esta fase");
			}
			this.getFaseActual().inicializarPartidos();
		}
	}
	//public Equipo getMejorEquipo;\\
}
