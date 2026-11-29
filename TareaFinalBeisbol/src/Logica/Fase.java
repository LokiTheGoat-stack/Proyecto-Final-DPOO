package Logica;
import java.util.Date;
public class Fase {
	private String nombre;
	private Date fechaComienzo;
	private Date fechaFinal;
	private int cantEquipos;
 
	//definicion del constructor
	public Fase(String nombre, Date fechaComienzo, Date fechaFinal, int cantEquipos) {
		setNombre(nombre);
	    setFechaComienzo(fechaComienzo);
	    setFechaFinal(fechaFinal);
	    setCantEquipos(cantEquipos);
	   
	}
   //definicion de getters y setters
	public String getNombre() {
	    return nombre;
	}
	public void setNombre(String nombre) {
	    // validar y asignar
	}

	public Date getFechaComienzo() {
	    return fechaComienzo;
	}
	public void setFechaComienzo(Date fechaComienzo) {
	    // validar y asignar
	}

	public Date getFechaFinal() {
	    return fechaFinal;
	}
	public void setFechaFinal(Date fechaFinal) {
	    // validar y asignar
	}

	public int getCantEquipos() {
	    return cantEquipos;
	}
	public void setCantEquipos(int cantEquipos) {
	    // validar y asignar
	}

}
