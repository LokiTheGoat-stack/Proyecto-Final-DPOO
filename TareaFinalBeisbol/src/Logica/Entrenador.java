package Logica;
public class Entrenador extends Pelotero { //TERMINADO

	private int aniosExperiencia;

	//definicon del constructor
	public Entrenador(String id, String nombre, int numero, int aniosEnEquipo, int aniosExperiencia) {
	    super(id, nombre, numero, aniosEnEquipo);
	    setAniosExperiencia(aniosExperiencia);
	    
	}
	//definicion de metodos setters y getttes
	
	public int getAniosExperiencia() {
	    return aniosExperiencia;
	}
	public void setAniosExperiencia(int aniosExperiencia) {
//se busca asegurar que los años de experiencia sean mayores que 0 , menores que 80
/*los años de exp del entrenador se llevan de la mano con los años que lleve en el equipo por lo que se generan 2 escenarios
1-el entrenador posee mas años de exp que años en el equipo, aqui asumimos que el entrenador cambio de equipo en determinado momento
2-el entrenador posee mas años en el equipo que años de exp, en este caso asumimos que dicha persona era un jugador y luego de un tiempo cambio a entrenador*/
		if(aniosExperiencia<0){
			throw new IllegalArgumentException("La cantidad de años en el equipo no debe ser negativa");
		}else if(aniosExperiencia>80)
			throw new IllegalArgumentException("Es imposible que un entrenador lleve"+aniosExperiencia+"años entrenando(debe de estar entre 0 y 100");
		this.aniosExperiencia=aniosExperiencia;
	}


}
