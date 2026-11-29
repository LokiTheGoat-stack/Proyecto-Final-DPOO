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
			    setPuntos(puntos);
			    setEstaActivo(estaActivo);
			}

	//definicion de getters y setters
			public String getNombre() {
			    return nombre;
			}
			public void setNombre(String nombre) {
			    //validar y asignar
			}

			public String getProvincia() {
			    return provincia;
			}
			public void setProvincia(String provincia) {
			    //validar y asignar
			}

			public int getCampeonatosParticipados() {
			    return campeonatosParticipados;
			}
			
			public void setCampeonatosParticipados(int campeonatosParticipados) {
			    // deben ser numeros no negativos 
				if(campeonatosParticipados<0)
					throw new IllegalArgumentException("La cantidad de campeonatos en las que participó el equipo no debe ser negativa");		    
			}
			public int getCampeonatosGanados() {
			    return campeonatosGanados;
			}
			public void setCampeonatosGanados(int campeonatosGanados) {
			    // validar y asignar
			}

			public String getMascota() {
			    return mascota;
			}
			public void setMascota(String mascota) {
			    // validar y asignar
			}

			public String getColor() {
			    return color;
			}
			public void setColor(String color) {
			    // validar y asignar
			}
			public String getDirector() {
			    return director;
			}
			public void setDirector(String director) {
			    // validar y asignar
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
			}

	/*metodos 
	public ArrayList<Bateador> getMejorBateador();
	public ArrayList<Jugador>  getLesionados();
	public ArrayList<Jugador>  getJugadorMasErrores;
	 * 
	 */
}
