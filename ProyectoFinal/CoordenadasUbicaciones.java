package ProyectoFinal;

import java.util.ArrayList;
import java.util.List;

public class CoordenadasUbicaciones {
	
	//Atributos
	private Ubicaciones ubicacion;
	private Integer coordenadaX;
	private Integer coordenadaY;
	public static List<CoordenadasUbicaciones> listaCoordenadas;
	
	//Constructores
	
	//Constructor principal
	public CoordenadasUbicaciones(Ubicaciones ubicacion, Integer coordenadaX, Integer coordenadaY) {
		
		this.ubicacion=ubicacion;
		this.coordenadaX=coordenadaX;
		this.coordenadaY=coordenadaY;
	}
	
	//Getter 
	
	public Ubicaciones getUbicacion() {
		return ubicacion;
	}

	public Integer getCoordenadaX() {
		return coordenadaX;
	}


	public Integer getCoordenadaY() {
		return coordenadaY;
	}

	public static List<CoordenadasUbicaciones> añadeCoordenas(){
		listaCoordenadas = new ArrayList<>();
		
		if(listaCoordenadas.isEmpty()) {
			
		listaCoordenadas.add(new CoordenadasUbicaciones(Ubicaciones.BASE_ATACANTE, 10, 80));
        listaCoordenadas.add(new CoordenadasUbicaciones(Ubicaciones.CALLE_PRINCIPAL, 30, 50));
        listaCoordenadas.add(new CoordenadasUbicaciones(Ubicaciones.ESTATUA, 45, 60));
        listaCoordenadas.add(new CoordenadasUbicaciones(Ubicaciones.HOTEL, 60, 40));
        listaCoordenadas.add(new CoordenadasUbicaciones(Ubicaciones.FLANCO_DERECHO, 80, 55));
        listaCoordenadas.add(new CoordenadasUbicaciones(Ubicaciones.FABRICA, 95, 20));
        listaCoordenadas.add(new CoordenadasUbicaciones(Ubicaciones.FUNDACION, 70, 80));
        listaCoordenadas.add(new CoordenadasUbicaciones(Ubicaciones.PUNTO_DE_CONTROL_A, 50, 20));
        listaCoordenadas.add(new CoordenadasUbicaciones(Ubicaciones.PUNTO_DE_CONTROL_B, 20, 15));
		}	
		return listaCoordenadas;
	}
	
}
