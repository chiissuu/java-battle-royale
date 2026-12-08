package ProyectoFinal;

/**
 * Clase base para todas las armas, por eso es abstracta solo se pueden crear objetos subclase.
 * Se puede asociar a un Personaje a través del atributo arma en la clase Personaje.
 */

public abstract class Arma implements Comparable<Arma> {

	// 1 · Atributos protegidos de un arma.
    protected String nombre;
    protected int danoCorto;
    protected int danoMedio;
    protected int danoLargo;
    protected double probCorto;
    protected double probMedio;
    protected double probLargo;

    // 2 · Constructores
	    // 2.1 · Constructor principal (mismos parámetros que la clase temporal, con rareza)
	    public Arma(String nombre, int danoCorto, double probCorto, int danoMedio, double probMedio, int danoLargo, double probLargo) {
	    	this.nombre = nombre;
	        this.danoCorto = danoCorto;
	        this.probCorto = probCorto;
	        this.danoMedio = danoMedio;
	        this.probMedio = probMedio;
	        this.danoLargo = danoLargo;
	        this.probLargo = probLargo;
	    }
	
	
	    // 2.2 · Constructor sin parametros (solo nombre, resto a 0)
	    public Arma(String nombre) {
	        this(nombre, 0, 0.0, 0, 0.0, 0, 0.0);
	    }

	 // 3 · Getters y setters
	 public String getNombre() {
	      return nombre;
	 }

	 public void setNombre(String nombre) {
	     this.nombre = nombre;
	 }

	 public int getDanoCorto() {
        return danoCorto;
    }

	 public void setDanoCorto(int danoCorto) {
	    this.danoCorto = danoCorto;
	}

	public int getDanoMedio() {
	    return danoMedio;
	}

	public void setDanoMedio(int danoMedio) {
	    this.danoMedio = danoMedio;
	}

	public int getDanoLargo() {
	    return danoLargo;
	}

	public void setDanoLargo(int danoLargo) {
	    this.danoLargo = danoLargo;
	}

	public double getProbCorto() {
	    return probCorto;
	}

	public void setProbCorto(double probCorto) {
	     this.probCorto = probCorto;
	}

	public double getProbMedio() {
	    return probMedio;
	}

	public void setProbMedio(double probMedio) {
	    this.probMedio = probMedio;
	}

	public double getProbLargo() {
	    return probLargo;
	}

	public void setProbLargo(double probLargo) {
	    this.probLargo = probLargo;
	}

    
    // 4 · Métodos funcionales

    // 4.2 · Método compareTo, para ordenar las armas en una lista
    @Override
    public int compareTo(Arma o) {
    	// compareToIgnorecase, compara ignorando mayusculas o minusculas
        return this.nombre.compareToIgnoreCase(o.nombre);
    }



    // 4.2 · Método equals, para comparar si dos armas son iguales (por nombre y rareza)
   // @Override
    //public boolean equals(Object obj) {
    //	
     //   if (this == obj) {
      //  	return true;
       // }
      //  
       // if (!(obj instanceof Arma)) {
       // 	return false;
       // }
//
//        Arma otra = (Arma) obj;
  //      
    //    return Objects.equals(this.nombre, otra.nombre) && this.rareza == otra.rareza;
    //}

    // 4.3 · Método toString, similar al de la clase temporal
    @Override
    public String toString() {
        return nombre + "(Daño Corta Distancia: " + danoCorto + "/" + (probCorto * 100) + "%, " +
               "Daño Media Distancia: " + danoMedio + "/" + (probMedio * 100) + "%, " +
               "Daño Larga Distancia: " + danoLargo + "/" + (probLargo * 100) + "%)";
    }
    
}


