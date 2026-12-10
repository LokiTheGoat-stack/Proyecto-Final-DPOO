package Logica;

public class Validaciones {
	// este metodo valida que el string intoducido solo pueda contener letras y espacios en blanco en una logitud
	// su onjetivo es validar varias palaras
	public static void validarPalabras(String letra_espacio) { 
	    if (letra_espacio == null) {
	        throw new IllegalArgumentException("el valor introducido no puede ser null");
	    }
	    letra_espacio = letra_espacio.trim();
	    if (letra_espacio.isEmpty()) {
	        throw new IllegalArgumentException("El valor introducido no puede estar vacio");
	    }
	    if (letra_espacio.length() < 3 || letra_espacio.length() > 30) {
	        throw new IllegalArgumentException("EL valor introducido debe tener entre 3 y 30 caracteres");
	    }
	    if (!letra_espacio.matches("[\\p{L} ]+")) {
	        throw new IllegalArgumentException("EL valor introducido solo puede contener letras y espacios");
	    }
	   
	}
 //este metodo valida que el string introducido contenda solo letras (sin espacios en blanco)
//su objetivo es validar una palabra
	
	public static void validarPalabra(String letra_sin_espacio){
		if (letra_sin_espacio == null) {
	        throw new IllegalArgumentException("el valor introducido no puede ser null");
	    }
		letra_sin_espacio = letra_sin_espacio.trim();
	    if (letra_sin_espacio.isEmpty()) {
	        throw new IllegalArgumentException("El valor introducido no puede estar vacio");
	    }
	    if (letra_sin_espacio.length() < 3 || letra_sin_espacio.length() > 13) {
	        throw new IllegalArgumentException("EL valor introducido debe tener entre 3 y 13 caracteres(no puede tener espacios en blanco)");
	    }
	    if (!letra_sin_espacio.matches("\\p{L}+")) {
	        throw new IllegalArgumentException("EL valor introducido solo puede contener letras y espacios");
	    }
	}
}