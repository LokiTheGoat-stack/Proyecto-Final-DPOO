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
	    this.nombre = nombre;
	}

	public Date getFechaComienzo() {
	    return fechaComienzo;
	}
	public void setFechaComienzo(Date fechaComienzo) {
	    this.fechaComienzo = fechaComienzo;
	}

	public Date getFechaFinal() {
	    return fechaFinal;
	}
	public void setFechaFinal(Date fechaFinal) {
	    this.fechaFinal = fechaFinal;
	}

	public int getCantEquipos() {
	    return cantEquipos;
	}
	public void setCantEquipos(int cantEquipos) {
	    this.cantEquipos = cantEquipos;
	}

}
