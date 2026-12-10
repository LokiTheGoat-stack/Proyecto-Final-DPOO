package Logica;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Date;
import java.util.concurrent.ThreadLocalRandom;
public class Fase {
	private String nombre;
	private LocalDate fechaComienzo;
	private LocalDate fechaFinal;
	private int cantEquipos;
	private ArrayList<Partido> partidos;
 
	//definicion del constructor
	public Fase(String nombre, LocalDate fechaComienzo, LocalDate fechaFinal, int cantEquipos) {
		setNombre(nombre);
	    setFechaComienzo(fechaComienzo);
	    setFechaFinal(fechaFinal);
	    setCantEquipos(cantEquipos);
	    this.partidos = new ArrayList<Partido>();
	   
	}
   //definicion de getters y setters
	public String getNombre() {
	    return nombre;
	}
	public void setNombre(String nombre) {
	    this.nombre = nombre;
	}

	public LocalDate getFechaComienzo() {
	    return fechaComienzo;
	}
	public void setFechaComienzo(LocalDate fechaComienzo) {
	    this.fechaComienzo = fechaComienzo;
	}

	public LocalDate getFechaFinal() {
	    return fechaFinal;
	}
	public void setFechaFinal(LocalDate fechaFinal) {
	    this.fechaFinal = fechaFinal;
	}

	public int getCantEquipos() {
	    return cantEquipos;
	}
	public void setCantEquipos(int cantEquipos) {
	    this.cantEquipos = cantEquipos;
	}
	public void addPartido(Partido x){
		this.partidos.add(x);
	}
	
	public ArrayList<Partido> getPartidos(){
		return this.partidos;
	}
	
	public void inicializarPartidos(){
		if (cantEquipos > 8){
			System.out.println("Inicializando Partidos con sistema Todos contra Todos para " + Controladora.serie.getEquiposActivos().size() + " equipos");
			inicializarPartidosFFA();
		}
		else{
			inicializarPartidosEliminatorias();
		}
		System.out.println(getPartidos().size() + " Partidos generados");
	}

	public void inicializarPartidosFFA(){
		// Vaciamos los partidos para evitar errores
		partidos.clear();
		
		ArrayList<Equipo> equiposTotal = Controladora.serie.getEquiposActivos();
		int n = equiposTotal.size();
		LocalDate fecha =  this.fechaComienzo;
		
		for (int i = 0; i < n; i++){
			for (int j = i + 1; j < n; j++){
			
				Equipo equipo = equiposTotal.get(i);
				Equipo equipoRestante = equiposTotal.get(j);
				
				// Crear el id
				String inicialesE = "" + equipo.getNombre().charAt(0) + equipo.getNombre().toUpperCase().charAt(1);
				String inicialesER = "" + equipoRestante.getNombre().charAt(0) + equipoRestante.getNombre().toUpperCase().charAt(1);
				String id = "F" + this.cantEquipos + inicialesE + "vs" + inicialesER;
				
				// Buscar un estadio
				int index = ThreadLocalRandom.current().nextInt(0, Controladora.serie.getEstadios().size() - 1);
				Estadio estadio = Controladora.serie.getEstadios().get(index);
				
				// Asignar carreras al azar
				int carreraA = ThreadLocalRandom.current().nextInt(0, 12);
				int carreraB = ThreadLocalRandom.current().nextInt(0, 12);
				if (carreraA == carreraB){
					carreraA += 1;
				}
				
				// Crear el y agrergar el partido
				Partido partido = new Partido(id, fecha, estadio, estadio.getCapacidad(), equipo, equipoRestante, carreraA, carreraB, false);
				this.addPartido(partido);
				fecha = fecha.plusDays(1);
			}
		}
	}
	
	public void inicializarPartidosEliminatorias(){
		// Vaciamos los partidos para evitar errores
		partidos.clear();
		
		ArrayList<Equipo> equiposTotal = Controladora.serie.getEquiposActivos();
		int n = equiposTotal.size();
		LocalDate fecha =  this.fechaComienzo;
		
		for (int i = 0; i < n -1 ; i += 2){
			Equipo equipo = equiposTotal.get(i);
			Equipo equipoB = equiposTotal.get(i + 1);
			
			for (int j = 0; j < 3; j++){  // Organiza 3 enfrentamientos para el par de equipos actual
		
				System.out.println("J = " + j);
				// Crear el id
				String inicialesE = "" + equipo.getNombre().charAt(0) + equipo.getNombre().toUpperCase().charAt(1);
				String inicialesER = "" + equipoB.getNombre().charAt(0) + equipoB.getNombre().toUpperCase().charAt(1);
				String id = "F" + this.cantEquipos + inicialesE + "vs" + inicialesER + j;	// Diferenciar los id los 3 partidos

				// Buscar un estadio
				int index = ThreadLocalRandom.current().nextInt(0, Controladora.serie.getEstadios().size() - 1);
				Estadio estadio = Controladora.serie.getEstadios().get(index);
				
				// Asignar carreras al azar
				int carreraA = ThreadLocalRandom.current().nextInt(0, 12);
				int carreraB = ThreadLocalRandom.current().nextInt(0, 12);
				if (carreraA == carreraB){
					carreraA += 1;
				}
				
				// Crear el y agrergar el partido
				Partido partido = new Partido(id, fecha, estadio, estadio.getCapacidad(), equipo, equipoB, carreraA, carreraB, false);
				this.addPartido(partido);

				fecha = fecha.plusDays(1);
			}
		}
	}
	
}
