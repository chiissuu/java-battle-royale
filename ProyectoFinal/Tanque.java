	package ProyectoFinal;
public class Tanque extends Personaje {
	
	//Constantes
	private static final Integer DURACION_ULTI = 5;
	private static final Integer DURACION_PASIVA = 3;
	private static final Integer BONUS_DEFENSA = 20;
	private static final Integer CURACION_ULTI = 30;
	private static final Integer COSTE_CARGA = 40;
	private static final Integer COSTE_ULTI = 80;
	
	//Aributos
	private boolean buffActivo;
	private Integer turnosRestantesPasiva;
	private Integer turnosUlti;
	private Integer cooldownMovEspecial;
	private Integer cooldownUlti;
	private boolean ultiActiva;
	
	//Constructor principal
	public Tanque(String nombre, Arma arma, Curacion curacion) {
		super(nombre, arma, curacion);
		this.ataque -= 20;
		this.defensa += 20;
		this.vidaMax += 50;
		this.vida = vidaMax;
		this.buffActivo=false;
		this.ultiActiva = false;
		this.turnosUlti = 0;
		this.turnosRestantesPasiva = 0;
		this.cooldownMovEspecial = 0;
		this.cooldownUlti = 0;
	}
	
	@Override
	
	public void recibirDaño(int danio) {
		
		if (ultiActiva) {
			danio = (int) (danio * 0.50);
		} else if(buffActivo) {
			danio = (int) (danio * (0.70));
		}
		vida -= danio;
		
		if(this.vida < 0) {
			this.vida = 0;
		}
		
		if(!buffActivo && vida <= 70) {
			habilidad();
		}
		
	}
	
	@Override
	
	public void habilidad() {
		buffActivo = true;
		turnosRestantesPasiva = DURACION_PASIVA;
		this.defensa+=BONUS_DEFENSA;
		System.out.println(nombre + " activa su pasiva: Piel de Hierro (+20 defensa, reducción de daño 30%)");
	}
	
	@Override
	
	//Este metodo se deberá de llamar una vez por turno
	public void procesarHabilidad() {
		if(this.buffActivo) {
			this.turnosRestantesPasiva--;
			
			if(this.turnosRestantesPasiva <= 0) {
			desactivarHabilidad();
			}
		}
	}
	@Override
	public void procesarUltimate() {
		if (this.ultiActiva) {
			this.turnosUlti--;

			if (this.turnosUlti <= 0) {
				this.ultiActiva = false;
				System.out.println(nombre + " pierde los efectos de MURO DE GUERRA");
			}
		}
	}
	 
	@Override
	
	public void desactivarHabilidad() {
		buffActivo = false;
	    defensa -= BONUS_DEFENSA;
	    System.out.println(nombre + " pierde los efectos de Piel de Hierro");
	  }
	@Override 
	
	public void movEspecial(Personaje enemigo) {
		
		if(this.cooldownMovEspecial > 0) {
			  System.out.println("Carga Destructora en cooldown: " + this.cooldownMovEspecial + " turnos restantes");
		      return;
		}
		
		if(this.pt < COSTE_CARGA) {
			System.out.print(this.nombre + " no tiene PT suficiente para Carga Destructora");
			return;
		}
		// Gasto de recursos
		this.pt -= COSTE_CARGA;
		this.cooldownMovEspecial = 4;
		
		// Cálculo de daño real

		int ataqueReal = this.ataque;
		//El enemigo utiliza unicamente el 80% de sus defensas para que el tanque ignore el 40 % restante para hacer mas daño
		int defensaIgnorada = (int)(enemigo.getDefensa() * 0.8);
		
		//EL daño final sera igual al ataque del tanque + la potencia del ataque - defensa ignorada
		//Math.max(0, daño) Esto evita cosas como el daño negativo o curar al enemigo por error
		int danioFinal = Math.max(0, ataqueReal + 30 - defensaIgnorada);

		enemigo.recibirDaño(danioFinal);

		System.out.println(nombre + " ejecuta CARGA DESTRUCTORA contra " + enemigo.getNombre());
		System.out.println("Daño realizado: " + danioFinal);

	}
	
	public void ultimate() {
		
		if(this.cooldownUlti > 0) {
			  System.out.println("Ultimate en cooldown: " + this.cooldownUlti + " turnos restantes");
		      return;
		}
		
		if(this.pt < COSTE_ULTI) {
			System.out.print(this.nombre + " no tiene PT suficiente para la Ultimate");
			return;
		}
		
		// Gasto de recursos
		this.pt -= COSTE_ULTI;
		this.cooldownUlti = 6;
		
		ultiActiva = true;
		turnosUlti = DURACION_ULTI;
		
		if(this.vida > 150) {
			this.vida=150;
		}

		vida += CURACION_ULTI;

		System.out.println(nombre + " se vuelve imparable durante " + DURACION_ULTI + " turnos y se cura +" + CURACION_ULTI);
	}
	
	
	public void reducirCooldowns() {
		if (this.cooldownMovEspecial > 0) {
			this.cooldownMovEspecial--;
		}
		
		if (this.cooldownUlti > 0) {
			this.cooldownUlti--;
		}
	}
	
	@Override
	
	public int getCostoMovEspPT() {
		return 40;
	}
	
	@Override
	
	public int getCostoUlti() {
		return 80;
	}
		public boolean getBuffActivo(){
				return buffActivo;

			}
			public Integer getcooldownUlti(){
				return cooldownUlti;

			}
			public Integer getcooldownMovEspecial(){
				return cooldownMovEspecial;

			}
	}
