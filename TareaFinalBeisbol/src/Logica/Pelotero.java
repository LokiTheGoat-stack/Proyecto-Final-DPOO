package Logica;

public abstract class Pelotero implements Identificador{
     
	private String id;
	private String nombre;
	private int numero;
	private int aniosEnEquipo;
	
	//definicion de los metodos implementados en la interface "Identificador"//
	     public String getId(){
			return id;
		}
		 public void setId(String id){
			
		}
     //definicion del constructor
		public Pelotero(String id, String nombre, int numero, int aniosEnEquipo) {
			setId(id);
		    setNombre(nombre);
		    setNumero(numero);
		    setAniosEnEquipo(aniosEnEquipo);
		}
	//definicion de metodos getters  setters
		 public String getNombre() {
			    return nombre;
		}
		public void setNombre(String nombre) {
		    Validaciones.validarString(nombre);
			this.nombre = nombre;
		}

		public int getNumero() {
			   return numero;
		}
		public void setNumero(int numero) {	  
			//el numero del jugador debe de estar entre 1 y 99

			if((numero<1) || (numero>99)){
	       throw new IllegalArgumentException("El número debe de estar entre 1 y 99");
			}
			else
				this.numero = numero;
		}

		public int getAniosEnEquipo() {
			  return aniosEnEquipo;
		}
		public void setAniosEnEquipo(int aniosEnEquipo) {
 //el numero de años que lleva el jugador en el equipo debe estar entre 0 y 80 y //			
			if(aniosEnEquipo<0){
				throw new IllegalArgumentException("La cantidad de años en el equipo no debe ser negativa");
			}else if(aniosEnEquipo>80)
				throw new IllegalArgumentException("Es imposible que un jugador lleve"+aniosEnEquipo+"años en un equipo(debe de estar entre 0 y 80");
		}

}