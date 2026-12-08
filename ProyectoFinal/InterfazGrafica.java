package ProyectoFinal;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.Scanner; 

// Clase auxiliar para la configuracion
class ConfiguracionPartida {
    private String nombreJugador;
    private String claseJugador;
    private String armaJugador;
    private Dificultad dificultad;

    // Constructor, Getters etc
    public ConfiguracionPartida(String n, String c, String a, Dificultad d) {
        this.nombreJugador = n;
        this.claseJugador = c;
        this.armaJugador = a;
        this.dificultad = d;
    }

    public String getNombreJugador() { return nombreJugador; }
    public String getClaseJugador() { return claseJugador; }
    public String getArmaJugador() { return armaJugador; }
    public Dificultad getDificultad() { return dificultad; }
}


public class InterfazGrafica extends JFrame {

    // Declaracion de componentes
    private JTextField txtNombre;
    private JComboBox<String> cbClase;
    private JComboBox<String> cbArma;
    private JComboBox<Dificultad> cbDificultad;
    private JButton btnIniciar;
    
    public InterfazGrafica() {
        super("PROYECTO FINAL: CONFIGURACIÓN");
        this.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        this.setSize(400, 300);
        this.setLayout(new BorderLayout(10, 10)); // Usamos BorderLayout

        inicializarComponentes();
        this.setLocationRelativeTo(null);
    }
    
    private void inicializarComponentes() {
        JPanel panelConfig = new JPanel(new GridLayout(5, 2, 10, 10)); 
        panelConfig.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10)); // Margen
        
        // Nombre
        panelConfig.add(new JLabel("Nombre del Personaje:"));
        txtNombre = new JTextField();
        panelConfig.add(txtNombre);
        
        // Clase
        panelConfig.add(new JLabel("Clase:"));
        String[] clases = {"TANQUE", "DPS", "SUPPORT"};
        cbClase = new JComboBox<>(clases);
        panelConfig.add(cbClase);
        
        // Arma
        panelConfig.add(new JLabel("Arma Inicial:"));
        String[] armas = {"MARTILLO", "RIFLE", "FRANCOTIRADOR"};
        cbArma = new JComboBox<>(armas);
        panelConfig.add(cbArma);

        // Dificultad
        panelConfig.add(new JLabel("Dificultad:"));
        // Crear componente grafico de dificultad
        cbDificultad = new JComboBox<>(Dificultad.values()); 
        panelConfig.add(cbDificultad);

        // Botón Iniciar
        btnIniciar = new JButton("Iniciar Partida (Automático)");
        btnIniciar.addActionListener(new ActionListener() {
            @Override
            public void actionPerformed(ActionEvent e) {
                iniciarPartida();
            }
        });
        
        this.add(panelConfig, BorderLayout.CENTER);
        this.add(btnIniciar, BorderLayout.SOUTH);
    }
    
    private void iniciarPartida() {
        String nombre = txtNombre.getText().trim();
        String clase = (String) cbClase.getSelectedItem();
        String arma = (String) cbArma.getSelectedItem();
        Dificultad dificultad = (Dificultad) cbDificultad.getSelectedItem();
        
        if (nombre.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Introduce un nombre.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Deshabilitar boton de inicio
        btnIniciar.setEnabled(false);
        this.setTitle("PROYECTO FINAL: PARTIDA EN CURSO...");
        
        // Ejecutamos en un hilo separado
        new Thread(() -> {
            
            ConfiguracionPartida config = new ConfiguracionPartida(nombre, clase, arma, dificultad);
            
            Partida partida = new Partida(
                config.getNombreJugador(),
                config.getClaseJugador(),
                config.getArmaJugador(),
                config.getDificultad()
            );

            partida.iniciarJuego(); // Ejecución del bucle de juego

            //  Mostrar resultado final y guardar logs 
            SwingUtilities.invokeLater(() -> {
                mostrarResultadoFinal(partida);
                
                // Cerrar la ventana de configuración
                this.dispose(); 
            });

        }).start();
    }
    
    // Mostramos el resultado
    public void mostrarResultadoFinal(Partida partida) {
        Personaje jugador = partida.getJugador();
        String mensaje;
        
        if (jugador.getVida() > 0) {
            mensaje = "!!! VICTORIA !!!\n";
            mensaje += jugador.getNombre() + " ha sobrevivido en dificultad " + partida.getDificultad() + "\n";
            mensaje += "Total de enemigos eliminados: " + jugador.getKills() + "\n";
        } else {
            mensaje = "--- DERROTA ---\n";
            mensaje += jugador.getNombre() + " ha sido eliminado. Fin del juego.\n";
            mensaje += "Total de enemigos eliminados: " + jugador.getKills() + "\n";
        }
        
        // Se guardan los logs
        Logs.getInstance().guardarLogsEnArchivo("log_partida_" + partida.getDificultad() + ".txt");
        
        JOptionPane.showMessageDialog(null, mensaje + "\nEl log detallado se ha guardado en el archivo.", "Resultado Final", JOptionPane.INFORMATION_MESSAGE);
    }
}