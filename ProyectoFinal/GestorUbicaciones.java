package ProyectoFinal;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class GestorUbicaciones {

    // 0 · Array de booleanos que indica si una ubicación ha sido eliminada (true) o sigue activa (false)
    private boolean[] ubicacionEliminada;

    
    // 1 · Contructor de la clase que inicializa el array de bolleanos de las ubicaciones.
    public GestorUbicaciones() {
        // Una posición por cada valor del enum Ubicaciones
        ubicacionEliminada = new boolean[Ubicaciones.values().length];
    }

    /** 2 · Metodo GenerarUbicaciones
     * Asigna una ubicación aleatoria a un personaje en cada turno, evitando ubicaciones eliminadas.
     */
    public void GenerarUbicacion(Personaje personaje) {
    	
    	// SI no hay personajes, se sale de la ejecucion del metodo.
        if (personaje == null) {
        	return;
        }

        // 2.1 · Construir lista de ubicaciones disponibles (no eliminadas)
        List<Ubicaciones> disponibles = new ArrayList<>();
        Ubicaciones[] todas = Ubicaciones.values();

        // Bucle for para ver si las ubciaciones siguen disponibles
        for (int i = 0; i < todas.length; i++) {
            if (!ubicacionEliminada[i]) {            // false , sigue activa
                disponibles.add(todas[i]);
            }
        }

        // 2.2 · Si no hay ninguna disponible, log y salida
        if (disponibles.isEmpty()) {
            Logs.getInstance().agregarLog("No hay ubicaciones disponibles para " + personaje.getNombre());
            return;
        }

        // 2.3 · Elegir una ubicación aleatoria de la lista de disponibles
        Random random = new Random();
        Ubicaciones nuevaUbi = disponibles.get(random.nextInt(disponibles.size()));

        // 2.4 · Asignar la ubicación al personaje
        Ubicaciones anterior = personaje.getUbicacion();
        personaje.setUbicacion(nuevaUbi);

        if (anterior == null) {
            Logs.getInstance().agregarLog(
                    personaje.getNombre() + " ha sido colocado en " + nuevaUbi
            );
        } else {
            Logs.getInstance().agregarLog(
                    personaje.getNombre() + " se ha movido de " + anterior + " a " + nuevaUbi
            );
            Logs.getInstance().agregarLogPorUbicacion(
                    personaje.getNombre() + " abandona " + anterior,
                    anterior
            );
        }

        Logs.getInstance().agregarLogPorUbicacion(
                personaje.getNombre() + " ha llegado a " + nuevaUbi,
                nuevaUbi
        );
    }

    /** 3 · Método EliminarUbicacion que
     * Marca una ubicación como eliminada (ya no se puede usar).
     */
    public void EliminarUbicacion(Ubicaciones ubicacion) {
        if (ubicacion == null) return;

        int index = ubicacion.ordinal();

        if (!ubicacionEliminada[index]) {
            ubicacionEliminada[index] = true;

            Logs.getInstance().agregarLog("Ubicacion eliminada: " + ubicacion);
            Logs.getInstance().agregarLogPorUbicacion(
                    "Ubicacion " + ubicacion + " ELIMINADA",
                    ubicacion
            );

            System.out.println("Ubicacion eliminada: " + ubicacion);
        }
    }

    /** 4 · Metodo MoverPersonajes
     * Mueve a los personajes según:
     *  - Si su ubicación ha sido eliminada , se mueven sí o sí.
     *  - Si no está eliminada:
     *      · Si está solo en esa ubicación , se mueve.
     *      · Si hay más personajes en esa ubicación , se queda para pelear.
     */
    public void MoverPersonajes(Personaje[] personajes) {
    	
        if (personajes == null) {
        	return;
        }

        for (Personaje personaje : personajes) {
        	
            if (personaje == null) {
            	continue;
            }
            
            // Si el personaje no teine vida, osea etsa muerto, se sale del bucle (por si acaso para evitar errores en otras clases)
            if (personaje.getVida() != null && personaje.getVida() <= 0){
            	continue; 
            }

            // Si el personaje no teinen ninguna unciacion asiganda se sale del bucle
            Ubicaciones ubiActual = personaje.getUbicacion();
            if (ubiActual == null) {
            	continue;
            }

            // ordial(), metodo de los enums que devulve su valor en el enum (0,1,2,3,4...)
            int indexUbi = ubiActual.ordinal();

            // 1 · Si la ubicación está eliminada, se tiene que mover sí o sí
            if (ubicacionEliminada[indexUbi]) {
                Logs.getInstance().agregarLog(
                        personaje.getNombre() + " estaba en " + ubiActual + " (ELIMINADA) y se ha tenido que mover."
                );
                Logs.getInstance().agregarLogPorUbicacion(
                        personaje.getNombre() + " abandona " + ubiActual + " porque ha sido eliminada.",
                        ubiActual
                );

                GenerarUbicacion(personaje); // asigna nueva ubicacion y loguea llegada dentro del metodo
                continue;
            }

            // 2 · Contar cuántos personajes (vivos) hay en la misma ubicación
            int compañerosEnMismaUbicacion = 0;

            for (Personaje otro : personajes) {
            	
                if (otro == null) {
                	continue;
                }
                if (otro == personaje) {
                	continue; // No se cuentan a si mismos 
                }
                
                if (otro.getVida() != null && otro.getVida() <= 0) {
                	continue; // Se ignorar los muertos
                }

                Ubicaciones ubiOtro = otro.getUbicacion();
                if (ubiActual == ubiOtro) { // Se puede usar == en vez de equals porque son enums
                    compañerosEnMismaUbicacion++;
                }
            }

            // 3 · Decisión según si está solo o acompañado
            if (compañerosEnMismaUbicacion == 0) {
                // Está solo -> se mueve
                Logs.getInstance().agregarLog(
                        personaje.getNombre() + " está solo en " + ubiActual + " y decide moverse."
                );
                Logs.getInstance().agregarLogPorUbicacion(
                        personaje.getNombre() + " abandona " + ubiActual + " porque está solo.",
                        ubiActual
                );

                GenerarUbicacion(personaje); // escoge nueva ubicación disponible y loguea llegada

            } else {
                // Hay al menos otro personaje, se queda para pelear
                Logs.getInstance().agregarLog(
                        personaje.getNombre() + " se queda en " + ubiActual +
                        " para luchar (hay " + compañerosEnMismaUbicacion + " jugador(es) más)."
                );
                Logs.getInstance().agregarLogPorUbicacion(
                        personaje.getNombre() + " permanece en " + ubiActual +
                        " para combatir con otros jugadores.",
                        ubiActual
                );
              
            }
        }
    }

    // Sobrecarga de metodos, esta vez le apsamos como parametro el array de Personajes que se crea
    // con la lectura de fichero y dificultad.
    public void MoverPersonajes(List<Personaje> personajes) {
        if (personajes == null) {
        	return;
        } else {
        	MoverPersonajes(personajes.toArray(new Personaje[0]));
        }
    }
}
