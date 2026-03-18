package observers;

import subject.TipoEvento;

public class CoordinadoraDisplay implements Observer {
	private String nombre;
	
	public CoordinadoraDisplay(String nombre) {
		this.nombre = nombre;
		
	}
	
	
	@Override
    public void update(TipoEvento tipo, String mensaje) {
        if ( tipo == TipoEvento.CONGESTION) {
            System.out.println(nombre + " (Coordinadora): " + mensaje);
        }
	}
}
