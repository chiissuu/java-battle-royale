package ProyectoFinal;

public class CreadorPersonaje {
	

	public static Personaje crearPersonaje (String nombre, String tipo, String nombreArma, Integer numCuraciones, Dificultad dificultad) {
		
		//En Función del tipo leido en el fichero se creará un personaje u otro
		
		//Creamos el objeto Arma según la dificultad
		Arma arma;
		
		switch (dificultad) {
		//Además como es obvio deberá recibir el nombre del arma como parámetro, para saber que arma se debe crear
		case FACIL:
			arma = CreadorArma.crearArmaFacil(nombreArma);
			break;
		case MEDIO:
			arma = CreadorArma.crearArmaMedia(nombreArma);
			break;
		case DIFICIL:
			arma = CreadorArma.crearArmaDificil(nombreArma);
			break;
			//En caso de que un personaje no tenga dificultad, se creara un arma facil por defecto
		default:
			arma = CreadorArma.crearArmaFacil(nombreArma);
			break;
		}
		
		//Creamos el objeto Curacion en base a la dificultad
		Curacion curacion = CreadorCuracion.crearCuracionPorDificultad(numCuraciones, dificultad);
		
		switch(tipo.toUpperCase()) {
		case "TANQUE":
			return new Tanque(nombre, arma, curacion);
		case "DPS":
            return new Dps(nombre, arma, curacion);
        case "SUPPORT":
            return new Support(nombre, arma, curacion);
        default:
            System.err.println("Tipo desconocido: " + tipo);
            return null;
		}
	}

}
