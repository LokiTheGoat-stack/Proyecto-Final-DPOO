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
		 public void setId(String id){
			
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
			    setEstaActivo(true);
			}

	//definicion de getters y setters
			public String getNombre() {
			    return nombre;
			}
			public void setNombre(String nombre) {
			    Validaciones.validarString(nombre);
			    this.nombre = nombre;
			}

			public String getProvincia() {
			    return provincia;
			}
			public void setProvincia(String provincia) {
				 Validaciones.validarString(provincia);
			    this.provincia = provincia;
			}

			public int getCampeonatosParticipados() {
			    return campeonatosParticipados;
			}
			
			public void setCampeonatosParticipados(int campeonatosParticipados) {
			    // deben ser numeros no negativos 
				if(campeonatosParticipados<0)
					throw new IllegalArgumentException("La cantidad de campeonatos en las que participó el equipo no debe ser negativa");	
				this.campeonatosParticipados = campeonatosParticipados;
			}
			public int getCampeonatosGanados() {
			    return campeonatosGanados;
			}
			public void setCampeonatosGanados(int campeonatosGanados) {
			    // validar y asignar
				this.campeonatosGanados = campeonatosGanados;
			}

			public String getMascota() {
			    return mascota;
			}
			public void setMascota(String mascota) {
				 Validaciones.validarString(mascota);
				this.mascota = mascota;
			}

			public String getColor() {
			    return color;
			}
			public void setColor(String color) {
			    // validar y asignar
				this.color = color;
			}
			public String getDirector() {
			    return director;
			}
			public void setDirector(String director) {
				 Validaciones.validarString(director);
				this.director = director;
			}

			public int getPuntos() {
			    return puntos;
			}
			public void setPuntos(int puntos) {
				// deben ser numeros no negativos 
				if(puntos<0)
					throw new IllegalArgumentException("La cantidad de puntos que posee el equipo no puede ser negativa");		    
			}
			public boolean isEstaActivo() {
			    return estaActivo;
			}
			public void setEstaActivo(boolean estaActivo) {
			    // validar y asignar
				this.estaActivo = estaActivo;
			}
			public void addIntegrante(Pelotero integrante){
				this.peloteros.add(integrante);
			}
			public void removeIntegrante (int i){
				System.out.println("Removiendo integrante" + i);
				this.peloteros.remove(i);
			}
			public ArrayList<Pelotero> getIntegrantes(){
				return this.peloteros;
			}
			public Pelotero getIntegrante(int i){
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
