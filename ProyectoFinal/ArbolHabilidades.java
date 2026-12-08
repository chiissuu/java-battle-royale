package ProyectoFinal;

public interface ArbolHabilidades {
	public void reducirCooldowns();
	public int getCostoMovEspPT();
	public int getCostoUlti();
	public void ultimate();
	public void procesarHabilidad();
	public void desactivarHabilidad();
	public void procesarUltimate();
	public void habilidad();
	public void movEspecial(Personaje enemigo);
}
