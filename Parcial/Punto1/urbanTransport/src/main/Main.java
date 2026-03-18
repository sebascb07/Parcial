package main;

import observers.ComunicacionesDisplay;
import observers.CoordinadoraDisplay;
import observers.Observer;
import observers.TecnicoDisplay;
import subject.SistemaMetroMovil;
import subject.TipoEvento;

public class Main {
	public static void main(String[] args) {

		SistemaMetroMovil metromovil = new SistemaMetroMovil();
		
		Observer samuel = new ComunicacionesDisplay("Samuel Perez");
		Observer carolina = new CoordinadoraDisplay("Carolina Niño");
		Observer roberto = new TecnicoDisplay("Roberto mena");
		
		metromovil.registerObserver(carolina);
		metromovil.registerObserver(samuel);
		metromovil.registerObserver(roberto);
		
		metromovil.nuevoEvento(TipoEvento.CONGESTION,"manifestaciones en la via calle 50, ruta principal g32");
		metromovil.nuevoEvento(TipoEvento.EVENTO,"Inaguracion de estacion principal del metro subterraneo");
		metromovil.nuevoEvento(TipoEvento.FALLA,"Reporte de puerta averiada de un articulado en funcionamiento ");
		
		
		
	}

}
