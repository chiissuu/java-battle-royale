package ProyectoFinal;

public class Support extends Personaje{
	//Constantes
	private static final Integer DURACION_ULTI = 5;
	private static final Integer DURACION_PASIVA = 3;
	private static final Integer BONUS_VIDA = 20;
	private static final Integer DANIO_ULTI = 30;
	private static final Integer COSTE_ORBE = 40;
	private static final Integer CURA_ORBE = 30;
	private static final Integer COSTE_ULTI = 80;
	private static final Integer CURA_ULTI = 60;
		
		//Aributos
	private boolean buffActivo;
	private boolean ultiActiva;
	private Integer turnosRestantesPasiva;
	private Integer turnosUlti;
	private Integer cooldownMovEspecial;
	private Integer cooldownUlti;
		
		
		//Constructor principal
	public Support (String nombre, Arma arma, Curacion curacion) {
		super(nombre, arma, curacion);
		this.defensa += 10;
		this.pt += 10;
		this.vidaMax += 20;
		this.vida = vidaMax;
		this.ataque -= 30;
		this.buffActivo=false;
		this.ultiActiva = false;
		this.turnosUlti = 0;
		this.turnosRestantesPasiva = 0;
		this.cooldownMovEspecial = 0;
		this.cooldownUlti = 0;
	}
			
		@Override
		
		public void habilidad() {
			buffActivo = true;
			turnosRestantesPasiva = DURACION_PASIVA;
			this.vida+=BONUS_VIDA;
			System.out.println(nombre + " activa su pasiva: Médico de combate (+20 de vida");
			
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
		    this.ataque -= BONUS_VIDA;
		    System.out.println(nombre + " pierde los efectos de Piel de Hierro");
		  }
		@Override 
		
		public void movEspecial(Personaje enemigo) {
			
			  // Si no hay objetivo, se aplica al propio Support
		    if (enemigo == null) {
		        enemigo = this;
		    }
			
			if(this.cooldownMovEspecial > 0) {
				  System.out.println("Carga Destructora en cooldown: " + this.cooldownMovEspecial + " turnos restantes");
			      return;
			}
			
			if(this.pt < COSTE_ORBE) {
				System.out.print(this.nombre + " no tiene PT suficiente para Orbe Sanador");
				return;
			}
			// Gasto de recursos
			this.pt -= COSTE_ORBE;
			this.cooldownMovEspecial = 4;
			
			//Calcula la vida que se va a curar
			
			//Se Curarán en base a un tercio de su defensa
			int curacion = CURA_ORBE + (this.defensa/3);
			
			//Math.min me servirá para capar la vida al máximo permitido, en este caso 120
			this.vida = Math.min(this.vida + curacion, 120);


			System.out.println(nombre + " ejecuta ORBE REGENERADOR");
			System.out.println("Curacion realizada: " + curacion);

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
			
			if(this.vida > 120) {
				this.ataque=120;
			}

			this.vida += CURA_ULTI;

			System.out.println(nombre + " se vuelve imparable durante " + DURACION_ULTI + " turnos y su daño aumenta a +" + DANIO_ULTI);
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

