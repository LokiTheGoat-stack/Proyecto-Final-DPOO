package Logica;

public class Validaciones {
	
	public static void validarString(String letra_espacio) { // este metedo valida que el string intoducido solo pueda contener letras y espacios en blanco en una logitud
	    if (letra_espacio == null) {
	        throw new IllegalArgumentException("el valor introducido no puede ser null");
	    }
	    letra_espacio = letra_espacio.trim();
	    if (letra_espacio.isEmpty()) {
	        throw new IllegalArgumentException("El valor introducido no puede estar vacio");
	    }
	    if (letra_espacio.length() < 5 || letra_espacio.length() > 30) {
	        throw new IllegalArgumentException("EL valor introducido debe tener entre 5 y 30 caracteres");
	    }
	    if (!letra_espacio.matches("[\\p{L} ]+")) {
	        throw new IllegalArgumentException("EL valor introducido solo puede contener letras y espacios");
	    }
	   
	}

}
