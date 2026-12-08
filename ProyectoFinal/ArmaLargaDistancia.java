package ProyectoFinal;

/*
 * Subclase ArmaDistancia de la clase Arma
 */

public class ArmaLargaDistancia extends Arma {

    // Constructor principal
	// El daño corto y medio de un arma a larga distancia es el mismo que el largo por logica
    public ArmaLargaDistancia(String nombre,
                              int danoLargo, double probLargo) {
        super(nombre,
        	  danoLargo, probLargo,
        	  danoLargo, probLargo,
              danoLargo, probLargo);
    }

    @Override
    public String toString() {
        return nombre + "(LARGA: " +
               danoLargo + "/" + (probLargo * 100) + "%)";
    }
}
