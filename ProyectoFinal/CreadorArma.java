package ProyectoFinal;

public class CreadorArma {
	
	public static Arma crearArma(String nombreArma) {

        switch (nombreArma.toUpperCase()) {

            case "MARTILLO":
                return new ArmaCortaDistancia("Martillo", 40, 0.8);

            case "KATANA":
                return new ArmaCortaDistancia("Katana", 50, 0.7);

            case "ESCOPETA":
                return new ArmaCortaDistancia("Escopeta", 70, 0.9);
                
            case "PISTOLA":
                return new ArmaCortaDistancia("Pistola", 20, 0.5);
                
            case "RIFLE":
                return new ArmaMediaDistancia("Rifle", 40, 0.6);
                
            case "REVOLVER":
                return new ArmaMediaDistancia("Revolver", 80, 0.9);   
                
            case "FRANCOTIRADOR":
                return new ArmaLargaDistancia("Francotirador", 70, 0.5);
                
            case "ARCO":
                return new ArmaLargaDistancia("Arco", 60, 0.6); 

            default:
                System.err.println("Arma desconocida: " + nombreArma);
                return new ArmaCortaDistancia("Puños", 10, 1.0); // arma básica por defecto
        }
    }
	
	/*
    *	Métodos según dificultad de la partida
	*/

    // Modo facil: menos daño
    public static Arma crearArmaFacil(String nombreArma) {
        Arma arma = crearArma(nombreArma);
        aplicarMultiplicadorDanio(arma, 0.5);   // 50% del daño base 
        return arma;
    }

    // Modo medio: daño normal
    public static Arma crearArmaMedia(String nombreArma) {
        Arma arma = crearArma(nombreArma);
        aplicarMultiplicadorDanio(arma, 0.75);    // 75% del daño base
        return arma;
    }

    // Modo dificl: mucho daño
    public static Arma crearArmaDificil(String nombreArma) {
        Arma arma = crearArma(nombreArma);
        aplicarMultiplicadorDanio(arma, 1.0);   // 100% del daño base 
        return arma;
    }

    // Escala todos los daños del arma
    private static void aplicarMultiplicadorDanio(Arma arma, double factor) {
        arma.setDanoCorto( (int) Math.round(arma.getDanoCorto()  * factor) );
        arma.setDanoMedio( (int) Math.round(arma.getDanoMedio()  * factor) );
        arma.setDanoLargo( (int) Math.round(arma.getDanoLargo()  * factor) );
    }
}
