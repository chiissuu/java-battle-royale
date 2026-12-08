package ProyectoFinal;

import java.util.ArrayList;
import java.util.List;
import java.util.Random;

public class Partida {

    private Personaje jugador;
    private List<Personaje> enemigosAI;
    private GestorUbicaciones gestorUbicaciones;
    private Dificultad dificultad;
    private int turnoActual;

    // Constantes
    private static final Integer CURACIONES_BASE_JUGADOR = 3; 

    public Partida(String nombre, String clase, String arma, Dificultad dificultad) {
        this.dificultad = dificultad;
        this.turnoActual = 1;
        this.gestorUbicaciones = new GestorUbicaciones();
        
        //Crear el personaje del jugador usando el CreadorPersonaje.
        this.jugador = CreadorPersonaje.crearPersonaje(
            nombre, clase, arma, CURACIONES_BASE_JUGADOR, dificultad
        );
        
        Logs.getInstance().agregarLog("Jugador creado: " + jugador.getNombre() + 
                                     " (" + clase + ") | Dificultad: " + dificultad);
        
        //Cargar enemigos AI
        this.enemigosAI = LectorPersonajes.cargarPersonajes(dificultad);
        Logs.getInstance().agregarLog("Enemigos AI cargados: " + enemigosAI.size());
    }

    public void iniciarJuego() {
        // Asignar ubicaciones iniciales a todos
        List<Personaje> todos = new ArrayList<>();
        todos.add(jugador);
        todos.addAll(enemigosAI);
        
        for (Personaje p : todos) {
            gestorUbicaciones.GenerarUbicacion(p);
        }

        // Bucle principal del juego
        while (jugador.getVida() > 0 && hayEnemigosVivos()) {
            Logs.getInstance().agregarLog("\n=== INICIO TURNO " + turnoActual + " ===");
            
            // FASE 1: mover personajes
            gestorUbicaciones.MoverPersonajes(todos); 
            
            // FASE 2: combate y acciones
            ejecutarAccionesDeTurno();
            
            // FASE 3:Procesar cooldowns y duracion habilidades
            mantenerTurno(todos);
            
            // Avance del turno
            turnoActual++;
            if (turnoActual > 100) { // Límite de turnos de 100 por seguridad
                Logs.getInstance().agregarLog("Limite de turnos alcanzado.");
                break;
            }
        }
        
        Logs.getInstance().agregarLog("\n=== PARTIDA FINALIZADA ===");
    }
    
    private void ejecutarAccionesDeTurno() {
        List<Personaje> todosVivos = obtenerPersonajesVivos();
        Random rand = new Random();

        // Itera sobre todos los personajes vivos
        for (Personaje atacante : todosVivos) {
            
            //Personaje oponente= lista de los personajes vivos que estan en la misma ubicacion que el atacante
            List<Personaje> oponentes = new ArrayList<>();
            for (Personaje p : todosVivos) {
                if (p != atacante && p.getUbicacion() == atacante.getUbicacion()) {
                    oponentes.add(p);
                }
            }

            if (!oponentes.isEmpty()) { //Solo se ejecuta si hay oponentes en la misma ubicacion
                //Personaje objetivo= seleccionar aleatoriamente un oponente de la lista
                Personaje objetivo = oponentes.get(rand.nextInt(oponentes.size()));
                
                int decision = rand.nextInt(100);

                if (decision < 10 && atacante.getVida() < atacante.getVidaMax() * 0.5 && atacante.getCuracion() != null && atacante.getCuracion().getCantidad() > 0) {
                    // 10% de probabilidad de curarse si tiene baja vida y dispone de curaciones
                    atacante.usarCuracion();
                    
                } else if (decision < 30) {
                    // 20% de probabilidad de usar Movimiento Especial
                    atacante.movEspecial(objetivo);
                    
                } else if (decision < 40) {
                    // 10% de probabilidadde usar Ultimate
                    atacante.ultimate();
                    
                } else if (decision < 60) {
                    // 20% de probabilidad de usar Habilidad (Pasiva/Buff)
                    atacante.habilidad();
                    
                } else {
                    // 40% de probabilidad de usar Ataque Básico
                    atacante.atacar(objetivo);
                }
            }
        }
    }

    private void mantenerTurno(List<Personaje> todos) {
        // Reducir cooldowns y procesar duración de habilidades/ultimates
        for (Personaje p : todos) {
            if (p.getVida() > 0) {
                p.reducirCooldowns();
                p.procesarHabilidad();
                p.procesarUltimate();
                
                // Recuperación de 10 PT por turno 
                p.setPt(Math.min(p.getPt() + 10, Personaje.PT_DEFAULT + 50));
            }
        }
        
        // Limpiar lista de enemigos muertos
        enemigosAI.removeIf(e -> e.getVida() <= 0);
        Logs.getInstance().agregarLog("Personajes AI restantes: " + enemigosAI.size());
    }

    private boolean hayEnemigosVivos() {
        return !enemigosAI.isEmpty();
    }
    
    private List<Personaje> obtenerPersonajesVivos() {
        List<Personaje> vivos = new ArrayList<>();
        if (jugador.getVida() > 0) {
            vivos.add(jugador);
        }
        for (Personaje e : enemigosAI) {
            if (e.getVida() > 0) {
                vivos.add(e);
            }
        }
        return vivos;
    }

    // Getters necesarios para la Interfaz
    public Personaje getJugador() { return jugador; }
    public Dificultad getDificultad() { return dificultad; }
}
