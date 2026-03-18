package subject;

import java.util.ArrayList;
import java.util.List;

import observers.Observer;

public class SistemaMetroMovil implements Subject {
	
	private List <Observer> observers = new ArrayList<>();
	private String evento;
	private TipoEvento tipo;
	
	@Override
	public void registerObserver(Observer o) {
		observers.add(o);
	}
	
	@Override
	public void removeObserver(Observer o) {
		observers.remove(o);
	}
	
	@Override
	public void notifyObserver() {
		for(Observer o : observers) {
			o.update(tipo,evento);
		}
	}
	public void nuevoEvento(TipoEvento tipo, String evento) {
		this.tipo = tipo;
		this.evento = evento;
		System.out.println("nuevo evento registrado: " + evento);
		notifyObserver();
	}
		
}
