package ProyectoFinal;

public class Curacion {

    private int salud;           // Cantidad de vida que restaura
    private int cantidad;       // Número de unidades disponibles

    // Constructor con parámetros
    public Curacion(int salud, int cantidad) {
        this.salud = salud;
        this.cantidad = cantidad;
    }

    // Getters y Setter

    public int getSalud() {
		return salud;
	}

	public void setSalud(int salud) {
		this.salud = salud;
	}

	 public int getCantidad() {
	        return cantidad;
	 }

    public void setCantidad(int cantidad) {
		this.cantidad = cantidad;
	}

	@Override
	public String toString() {
		return "Curacion [salud=" + salud + ", cantidad=" + cantidad + "]";
	}

	
}