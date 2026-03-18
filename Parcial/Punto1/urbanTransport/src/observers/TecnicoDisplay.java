package observers;

import subject.TipoEvento;

public class TecnicoDisplay implements Observer {
	private String nombre;
	
	public TecnicoDisplay(String nombre) {
		this.nombre = nombre;
		
	}
	
	@Override
	public void update(TipoEvento tipo, String mensaje) {
        if ( tipo == TipoEvento.FALLA) {
            System.out.println(nombre + " (Coordinadora): " + mensaje);
        }
        
	}
}