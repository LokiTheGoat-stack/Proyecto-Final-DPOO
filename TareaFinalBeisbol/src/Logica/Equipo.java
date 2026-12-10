package Logica;
import java.util.ArrayList;
public class Equipo implements Identificador{

	private ArrayList<Pelotero> peloteros =new ArrayList<Pelotero>();
	private String id;
	private String nombre;
	private String provincia;
	private int campeonatosParticipados;
	private int campeonatosGanados;
	private String mascota;
	private String color;
	private String director;
	private int puntos;
	private boolean estaActivo;

	//definicion de los metodos implementados en la interface "Identificador"//
	public String getId(){
		return id;
	}
	@Override
	public void setId(String id){
       Validaciones.validarPalabra(id);
       this.id=id;
	}
	//definicion del constructor
	public Equipo(String id, String nombre, String provincia, int campeonatosParticipados, int campeonatosGanados, String mascota, String color, String director) {
		setId(id);
		setNombre(nombre);
		setProvincia(provincia);
		setCampeonatosParticipados(campeonatosParticipados);
		setCampeonatosGanados(campeonatosGanados);
		setMascota(mascota);
		setColor(color);
		setDirector(director);
		setPuntos(0);
		activar();
	}

	//definicion de getters y setters
	public String getNombre() {
		return nombre;
	}
	public void setNombre(String nombre) {
		Validaciones.validarPalabras(nombre);
		this.nombre = nombre;
	}

	public String getProvincia() {
		return provincia;
	}
	public void setProvincia(String provincia) {
		Validaciones.validarPalabras(provincia);
		this.provincia = provincia;
	}

	public int getCampeonatosParticipados() {
		return campeonatosParticipados;
	}

	public void setCampeonatosParticipados(int campeonatosParticipados) { 
		if(campeonatosParticipados<0)
			throw new IllegalArgumentException("La cantidad de campeonatos en las que participó el equipo no puede ser negativa");	
		this.campeonatosParticipados = campeonatosParticipados;
	}
	public int getCampeonatosGanados() {
		return campeonatosGanados;
	}
	public void setCampeonatosGanados(int campeonatosGanados) {
		if (campeonatosGanados <0 || campeonatosGanados>campeonatosParticipados)
			throw new IllegalArgumentException("La cantidad de campeonatos que gano el equipo no puede ser un numero negativo ni superior a la cantidad de campeonatos en los que participo");
		this.campeonatosGanados = campeonatosGanados;
	}

	public String getMascota() {
		return mascota;
	}
	public void setMascota(String mascota) {
		Validaciones.validarPalabra(mascota);
		this.mascota = mascota;
	}

	public String getColor() {
		return color;
	}
	public void setColor(String color) {
		Validaciones.validarPalabras(color);
		this.color = color;
	}
	public String getDirector() {
		return director;
	}
	public void setDirector(String director) {
		Validaciones.validarPalabras(director);
		this.director = director;
	}

	public int getPuntos() {
		return puntos;
	}
	public void setPuntos(int puntos){
		if(puntos<0 || puntos > 500)
			throw new IllegalArgumentException("La cantidad de puntos que posee el equipo no puede ser negativa ni superior a 500");		    
		this.puntos=puntos;
	}
	//no es necesario un set para datos bool [mentira]
	//solo se aceptan valores "true" o "false", por tanto se valida desde la interfaz
	
	public void activar(){
		this.estaActivo = true;
	}
	public void desactivar(){
		this.estaActivo = false;
	}
	public boolean getEstaActivo() {
		return estaActivo;
	}
	public void addPelotero(Pelotero integrante){
		this.peloteros.add(integrante);
	}
	public void removePelotero(int i){
		System.out.println("Removiendo integrante" + i);
		this.peloteros.remove(i);
	}
	public ArrayList<Pelotero> getPeloteros(){
		return this.peloteros;
	}
	public Pelotero getPelotero(int i){
		return this.peloteros.get(i);
	}

	public ArrayList<Jugador>  getLesionados(){ //este metodo devuelve una lista de jugadores lesionados
		ArrayList<Jugador> lesionados= new ArrayList<Jugador> ();
		for(Pelotero p: peloteros){
			if(p instanceof Jugador){
				Jugador j = (Jugador) p;
				if(!j.getLesiones().isEmpty()){
					lesionados.add(j);	

				}
			}

		}
		return lesionados;
	}
	public Pelotero getJugadorMasErrores(){ //este metodo devuelve el jugador que mas errores cometio
		ArrayList<Pelotero> errores= new ArrayList<Pelotero> ();
		int maxErrores = -1;
		Pelotero peorDeTodos = peloteros.get(0);
		for(Pelotero e: peloteros){
			if(e instanceof Jugador){
				Jugador peor = (Jugador)e;	
				if(!peor.getErrores().isEmpty()){
					if(peor.getErrores().size() > maxErrores){
						maxErrores=peor.getErrores().size();
						peorDeTodos = peor;
					}
				}
			}

		}
		return peorDeTodos;
	}
	public Pelotero getMejorJugador (){ //Metodo que busca el mejor jugador teniendo en cuenta los hits(1punto) y los homeruns(3 puntos);
		int puntosTotales=0;
		int mayorPuntos=-1;
		Pelotero mejor = peloteros.get(0);
		for(Pelotero p: peloteros){
			if(p instanceof Jugador){
				Jugador xd= (Jugador) p;
				int puntosHits = xd.getHits();
				int puntosHomeRuns=xd.getHomeRuns()*3;
				puntosTotales=puntosHits+puntosHomeRuns;
				if(mayorPuntos<puntosTotales){
					mayorPuntos=puntosTotales;
					mejor = xd;
				}
			}
		}
		return mejor;
	}

}
