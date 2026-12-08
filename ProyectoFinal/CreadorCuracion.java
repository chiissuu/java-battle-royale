package ProyectoFinal;

public class CreadorCuracion {
	
	public static Curacion crearCuracionPorDificultad(Integer numCuraciones, Dificultad dificultad) {
		//La curacion siempre será fija independientemente de la dificultad, lo que variará será el numero de curaciones
		int curacionPorUso = 30;
		
		switch (dificultad) {
        case FACIL:
            return new Curacion(curacionPorUso, numCuraciones + 2);
        case MEDIO:
            return new Curacion(curacionPorUso, numCuraciones);
        case DIFICIL:
        	//Aquí para evitar erroes haremos uso de Math.max para evitar que cualquier personaje tenga menos de una curacion
            return new Curacion(curacionPorUso, Math.max(1, numCuraciones - 1));
        default:
            return new Curacion(curacionPorUso, numCuraciones);
		}
	}
}
