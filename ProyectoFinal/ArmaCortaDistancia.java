package ProyectoFinal;

/*
 * Subclase ArmaDistancia de la clase Arma
 */

public class ArmaCortaDistancia extends Arma {

    // Constructor principal
    public ArmaCortaDistancia(String nombre,
                              int danoCorto, double probCorto) {
        super(nombre,
              danoCorto, probCorto,
              5, 0.5,
              2, 0.1);
    }

    @Override
    public String toString() {
        return nombre + "(CORTA: " +
               danoCorto + "/" + (probCorto * 100) + "%)";
    }
}
