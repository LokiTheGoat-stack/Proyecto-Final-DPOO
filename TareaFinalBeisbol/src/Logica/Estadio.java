package Logica;
public class Estadio {
	private String nombre;
	private int capacidad;
	private String provincia;

	//definicion del constructor
	public Estadio(String nombre, int capacidad, String provincia) {
	    setNombre(nombre);
	    setCapacidad(capacidad);
	    setProvincia(provincia);
	}
	//definicion de getters y setters
	public String getNombre() {
	    return nombre;
	}
	public void setNombre(String nombre) {
	    Validaciones.validarPalabras(nombre);
	    this.nombre = nombre;
	}
	public int getCapacidad() {
	    return capacidad;
	}
	public void setCapacidad(int capacidad) {
		if(capacidad <0 || capacidad > 60000)
			throw new IllegalArgumentException("La capacidad del estadio no puede ser negativa ni superior a 60000");		    
		this.capacidad = capacidad;
	}
	public String getProvincia() {
	    return provincia;
	}
	public void setProvincia(String provincia) {
	    Validaciones.validarPalabras(nombre);
	    this.provincia = provincia;
	}


}
