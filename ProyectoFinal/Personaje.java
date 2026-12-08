package ProyectoFinal;

import java.util.Random;

public abstract class Personaje implements ArbolHabilidades {
	//Constantes
	public static final Integer VIDA_DEFAULT = 100;
	public static final Integer ATAQUE_DEFAULT = 100;
	public static final Integer DEFENSA_DEFAULT = 100;
	public static final Integer PT_DEFAULT = 100;
	
	//Atributos
	protected String nombre;
	protected Integer vida;
	protected Integer ataque;
	protected Integer defensa;
	protected Integer pt;
	protected Integer vidaMax;
	protected Arma arma;
	protected Curacion curacion;
	protected Ubicaciones ubicacion;
	protected int kills;
	protected String tipo;

	 
	
	//Constructores
	
	/*public Personaje(String nombre) {
		this(nombre, ATAQUE_DEFAULT);
	}
	
	public Personaje(String nombre, Integer vida) {
		this(nombre, vida, ATAQUE_DEFAULT);
	}
	
	public Personaje(String nombre, Integer vida, Integer ataque) {
		this(nombre, vida, ataque, DEFENSA_DEFAULT);
	}
	
	public Personaje(String nombre, Integer vida, Integer ataque, Integer defensa) {
		this(nombre, vida, ataque, defensa, PT_DEFAULT);
	}
	*/
	//Constructor principal
	public Personaje(String nombre, Arma arma, Curacion curacion) {
	
		this.nombre=nombre;
		this.arma = arma;
		this.vidaMax = VIDA_DEFAULT;
		this.vida = vidaMax;
		this.ataque=ATAQUE_DEFAULT;
		this.defensa=DEFENSA_DEFAULT;
		this.pt=PT_DEFAULT;
		this.curacion = curacion; 
		this.kills = 0;
	}
	
	
	public void recibirDaño(int danio) {
		vida -= danio;
		if (vida < 0) {
			vida = 0;
		}
	}
	
	public void usarCuracion() {
		if (curacion == null || curacion.getCantidad() <= 0) {
		        System.out.println(nombre + " no tiene curaciones disponibles.");
		        return;
		}

		int cantidadCurada = curacion.getSalud();
		    
		this.vida = Math.min(this.vida + cantidadCurada, vidaMax);

		curacion.setCantidad(curacion.getCantidad() - 1);

		String mensaje = nombre + " usa una curación y recupera " + cantidadCurada + " puntos de vida.";
	    System.out.println(mensaje);
	    Logs.getInstance().agregarLog(mensaje);

	}

	public int atacar(Personaje enemigo) {
    Random random = new Random();
		
    //Potencial Ofensivo (Ataque del Personaje + Daño Medio del Arma)

    int potencialOfensivo = this.getAtaque() + this.getArma().getDanoMedio();
	int danoMinimoAleatorio = random.nextInt(11) + 10;
    
    //DañoFinal=potencialOfensivo - defensaEnemigo
    int danoFinal = potencialOfensivo - (int) Math.round(enemigo.getDefensa()); 

    danoFinal = Math.max(danoMinimoAleatorio, danoFinal);

    enemigo.recibirDaño(danoFinal);
    
    // Si el enemigo muere, sumamos kill
    if (enemigo.getVida() <= 0) {
        this.kills++;
        // opcional: log de kill
        Logs.getInstance().agregarLog(
            this.getNombre() + " ha eliminado a " + enemigo.getNombre()
        );
        Logs.getInstance().agregarHistorial(
            this.getNombre() + " ha matado a " + enemigo.getNombre()
        );
    }

    System.out.println(this.getNombre() + " ataca a " + enemigo.getNombre() 
        + " causando " + danoFinal + " puntos de daño."); 
    
    
    return danoFinal;
}
	
	//Getter y Setter
	
	public String getNombre() {
		return nombre;
	}
	public Curacion getCuracion() {
		return curacion;
	}

	public void setNombre(String nombre) {
		this.nombre = nombre;
	}

	public Integer getVida() {
		return vida;
	}

	public void setVida(Integer vida) {
		this.vida = vida;
	}

	public Integer getAtaque() {
		return ataque;
	}

	public void setAtaque(Integer ataque) {
		this.ataque = ataque;
	}

	public Integer getDefensa() {
		return defensa;
	}

	public void setDefensa(Integer defensa) {
		this.defensa = defensa;
	}

	public Integer getPt() {
		return pt;
	}

	public void setPt(Integer pt) {
		this.pt = pt;
	}
	
	public Arma getArma() {
		return arma;
	}

	public void setArma(Arma arma) {
		this.arma = arma;
	}

	public Ubicaciones getUbicacion() {
		return ubicacion;
	}

	public void setUbicacion(Ubicaciones ubicacion) {
		this.ubicacion = ubicacion;
	}

	public int getKills() {
		return kills;
	}

	public void setKills(int kills) {
		this.kills = kills;
	}
	public Integer getVidaMax() {
		return vidaMax;
	}

	//toString
	

	@Override
	public String toString() {
		return "Personaje [nombre=" + nombre + ", vida=" + vida + ", ataque=" + ataque + ", defensa=" + defensa + ", pt=" + pt + "]";
	}
	@Override
	public abstract void ultimate();
	public abstract void procesarHabilidad();
	public abstract void desactivarHabilidad();
	public abstract void movEspecial(Personaje enemigo);
	public abstract int getCostoMovEspPT();
	public abstract int getCostoUlti();
	public abstract void habilidad();
	public abstract void procesarUltimate();
	public abstract void reducirCooldowns();
	public abstract Integer getcooldownMovEspecial();
    public abstract Integer getcooldownUlti();
	
}