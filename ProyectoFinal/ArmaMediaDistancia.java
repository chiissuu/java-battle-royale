package ProyectoFinal;

/*
 * Subclase ArmaDistancia de la clase Arma
 */

public class ArmaMediaDistancia extends Arma {

    // Constructor principal
	// El daño corto de un arma a media distancia es el mismo que el medio por logica
    public ArmaMediaDistancia(String nombre,
                              int danoMedio, double probMedio) {
        super(nombre,
        	  danoMedio, probMedio,          // corto
              danoMedio, probMedio,
              20, 0.2);         // largo
    }


    @Override
    public String toString() {
        return nombre + "(MEDIA: " +
               danoMedio + "/" + (probMedio * 100) + "%)";
    }
}
