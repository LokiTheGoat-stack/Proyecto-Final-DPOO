package Logica;
public class Estadio {
	private String nombre;
	private int capacidad;
	private String provincia;

	//definicion del constructor
	public Estadio(String nombre, int capacidad, String provincia) {
	    this.nombre = nombre;
	    this.capacidad = capacidad;
	    this.provincia = provincia;
	}
	//definicion de getters y setters
	public String getNombre() {
	    return nombre;
	}
	public void setNombre(String nombre) {
	    // validar y asignar
	}
	public int getCapacidad() {
	    return capacidad;
	}
	public void setCapacidad(int capacidad) {
	    //validar y asignar
	}
	public String getProvincia() {
	    return provincia;
	}
	public void setProvincia(String provincia) {
	    //validar y asignar
	}


}
