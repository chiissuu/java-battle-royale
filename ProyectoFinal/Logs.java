package ProyectoFinal;

import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

/**
 * Clase Logs: Se utiliza para organizar y guardar todos los mensajes del programa en listas.
 *	- Usar Logs.getInstance()
 * - Guarda:
 *      * Log global de eventos (registros)
 *      * Logs por ubicación (logsPorUbicacion[Ubicaciones.ordinal()])
 *      * Logs de kills (killLogs)
 *
 */
public class Logs {

    private static final int MAX_LOGS = 100000; // Límite de registros en cada lista

    // Log global
    private List<String> registros;

    // Logs por ubicación (una lista por cada valor del enum Ubicaciones)
    private List<String>[] logsPorUbicacion;

    // Logs de muertes (kills)
    private List<String> killLogs;

    // Instancia logs
    private static Logs instancia;

    // 1 · Constructor 
    private Logs() {
        this.registros = new ArrayList<>();
        this.killLogs = new ArrayList<>();
        this.logsPorUbicacion = new ArrayList[Ubicaciones.values().length];

        // Inicializar cada lista de cada ubicacion dentro de logsPorUbicacion
        for (int i = 0; i < logsPorUbicacion.length; i++) {
            logsPorUbicacion[i] = new ArrayList<>();
        }
    }

    /** 2.1 · Metodo estatico getInstance de tipo Logs
     * Devuelve la instancia única global
     */
    public static Logs getInstance() {
        if (instancia == null) {
            instancia = new Logs();
        }
        return instancia;
    }
    
    // 2.2 · Metodo para agregar un log global
    public void agregarLog(String log) {
    	
    	// si supera el limite se elima el log mas antiguo (no creo que pase)
        if (registros.size() >= MAX_LOGS) {
            registros.remove(0); // eliminar el más antiguo
        }
        
        registros.add(log);
    }

    // 2.3 · Metodo para obtener un log especifico apsandole su indice por parametro.
    public String obtenerLog(int index) {
        if (index >= 0 && index < registros.size()) {
            return registros.get(index);
        }
        return null;
    }

    // 2.4 · Metodo para obetner todos los logs del progarama, te devuelve una lista con todos ellos.
    public List<String> obtenerTodosLosLogs() {
        return new ArrayList<>(registros);
    }

    // 2.5 · Metodo para borra rodos los logs, los elementos de la lista dejandola vacia con size a 0.
    public void limpiarLogs() {
        registros.clear();
        for (List<String> lista : logsPorUbicacion) {
            lista.clear();
        }
        killLogs.clear();
    }


    // 2.6 · Metodo para obtener la cantidad de logs con size
    public int obtenerCantidadDeLogs() {
        return registros.size();
    }

    // 2.7 · Metodo para preguntar si la lista de registros esta vacia devolviendo true o false.
    public boolean estaVacio() {
        return registros.isEmpty();
    }

    // 2.8 · Metodo que devuleve le ultimo log de la lista.
    public String obtenerUltimoLog() {
        if (!registros.isEmpty()) {
            return registros.get(registros.size() - 1);
        }
        return null;
    }

    /** 2.9 · Metodo que guarda todos los logs en un archivo final como se pide en el enunciado de la practica.
     * Guarda el log global en un archivo de texto.
     * Sobrescribe el archivo si ya existe.
     */
    public void guardarLogsEnArchivo(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName, false))) { // append=false
            for (String log : registros) {
                writer.write(log);
                writer.newLine();
            }
            System.out.println("Logs guardados en el archivo: " + fileName);
        } catch (IOException e) {
            System.err.println("Error al guardar los logs en el archivo: " + e.getMessage());
        }
    }

    // 3.1 · Metodo para agregar los logs de las ubicaciones, se le pasa como parametro el log y la ubicacion
    public void agregarLogPorUbicacion(String log, Ubicaciones ubicacion) {
        int index = ubicacion.ordinal();
        List<String> logs = logsPorUbicacion[index];

        if (logs.size() >= MAX_LOGS) {
            logs.remove(0); // Elimina el más antiguo si supera el límite
        }
        logs.add(log);

    }

    // 3.2 Metodo que obtiene un log dependiendo de la ubicacion
    public List<String> obtenerLogsPorUbicacion(Ubicaciones ubicacion) {
        int index = ubicacion.ordinal();
        return new ArrayList<>(logsPorUbicacion[index]);
    }

    //3.3 Metodo que borra todos los logs de una ubicacion determinada.
    public void limpiarLogsPorUbicacion(Ubicaciones ubicacion) {
        int index = ubicacion.ordinal();
        logsPorUbicacion[index].clear();
    }

    // 3.4 Metodo que limpia TODOS los logs de TODAS las ubicaciones
    public void eliminarLogsporUbicacion() {
        for (int i = 0; i < logsPorUbicacion.length; i++) {
            logsPorUbicacion[i].clear();
        }
    }

    //3.5 · Metodo que obtiene la cantidad de los de una ubicacion determinada
    public int obtenerCantidadDeLogsPorUbicacion(Ubicaciones ubicacion) {
        int index = ubicacion.ordinal();
        return logsPorUbicacion[index].size();
    }

    // 3.6 Metodo que obtiene el ultimo log de una ubicacion determianda.
    public String obtenerUltimoLogPorUbicacion(Ubicaciones ubicacion) {
        int index = ubicacion.ordinal();
        List<String> logs = logsPorUbicacion[index];
        if (!logs.isEmpty()) {
            return logs.get(logs.size() - 1);
        }
        return null;
    }

    // 4.1 · Metodo que agrega los logs de las kills de la clase Batalla
    public void agregarHistorial(String log) {
        System.out.println("Intentando agregar log a killLogs: " + log);
        if (killLogs.size() >= MAX_LOGS) {
            System.out.println("Se ha alcanzado el límite de logs de kills, eliminando el más antiguo...");
            killLogs.remove(0);
        }
        killLogs.add(log);
    }

    // 4.2 · Metodo que delvulve una copia de la lisya de las kills.
    public List<String> getKillLogs() {
        return new ArrayList<>(killLogs);
    }
}

