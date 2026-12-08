package ProyectoFinal;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.ArrayList;
import java.util.Collections;


public class LectorPersonajes {
	
	public static List<Personaje> cargarPersonajes(Dificultad dificultad){
		
		List<Personaje> todosLosPersonajes = new ArrayList<Personaje>();//Servirá para leerme todos los personajes del fichero 
		List<Personaje> personajesSeleccionados = new ArrayList<Personaje>(); 
		BufferedReader br = null;
		File rutaFichero = new File("ProyectoFinal\\personajes.txt");
		Integer maxPersonajes = numPersonajesPorDificultad(dificultad);
		
		
		try{
			br = new BufferedReader(new FileReader(rutaFichero));
			String linea; //variable auxiliar que nos servirá para ir leyendo el fichero linea por linea
			
			  while ((linea = br.readLine()) != null) { //Mientras que no sea el final del fichero
                  String[] datos = linea.split(";"); //Establecemos el delimitador que será el ;

                  if (datos.length == 4) { //Si la linea es igual a 4 campos
                  
                	  String nombre = datos[0];
                	  String tipo = datos[1];
                	  String nombreArma = datos[2];
                	  Integer numCuraciones = Integer.parseInt(datos[3]); //Importante parsear el numero de curaciones a entero ya que estamos leyendo texto
                  //Cuando hemos sacado ya todos los campos del fichero es momento de llamar a la funcion crearPersonaje patra que se vayan creando segun se van Leyendo
                	  
                	  Personaje personaje= CreadorPersonaje.crearPersonaje(nombre, tipo, nombreArma, numCuraciones, dificultad);
                	 
                	  if(personaje != null) { //Si el personaje se ha creado correctamente lo añadimos a la lista de personaje
                		  todosLosPersonajes.add(personaje);
                	  	}
                  	}
                }
	      } catch (IOException e) {
              System.err.println("Error al leer el fichero: " + e.getMessage());
          } finally {
              try {
                  if (br != null) br.close();
              } catch (IOException e) {
                  System.err.println("Error al cerrar el BufferedReader: " + e.getMessage());
              }
          }
		
		//Con el metodo Collections.suffle reordenaré toda la lista de peronajes para que no siempre spawneen los mismos siempre que se juega una nueva partida
		Collections.shuffle(todosLosPersonajes);
		
		//Nos recorremos toda la lista de personajes reorganizada para quedarme solo con el numero de personajes de la dificultad
		//Math.min me sirve para quedarme siempre con el mínimo que en este caso es maxPersonajes 
		for (int i = 0; i < Math.min(maxPersonajes, todosLosPersonajes.size()); i++) {
            personajesSeleccionados.add(todosLosPersonajes.get(i));
        }

        return personajesSeleccionados;
	}
	
	// Metodo privados esenciale para Cargar los Personajes
	
    private static int numPersonajesPorDificultad(Dificultad dificultad) {
        switch (dificultad) {
            case FACIL:
                return 8;
            case MEDIO:
                return 12;
            case DIFICIL:
                return 15;
            default:
                return 8;
        }
    }
}
