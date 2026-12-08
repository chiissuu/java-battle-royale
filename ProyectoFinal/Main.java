package ProyectoFinal;


public class Main {
    public static void main(String[] args) {
        // Inicializar el gestor de logs 
        Logs.getInstance().limpiarLogs(); 
        
        // Crear la instancia de la ventana (subclase de JFrame)
        InterfazGrafica gui = new InterfazGrafica();
        
        // Establecer visible la ventana
        gui.setVisible(true); 
    }
}
