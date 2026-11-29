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
}
