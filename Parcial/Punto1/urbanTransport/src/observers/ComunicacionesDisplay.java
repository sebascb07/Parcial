package observers;
import subject.TipoEvento;

public class ComunicacionesDisplay implements Observer {
	private String nombre;
	
	
	public ComunicacionesDisplay(String nombre) {
		this.nombre = nombre;
		
	}
			
	@Override
    public void update(TipoEvento tipo, String mensaje) {
        if (tipo == TipoEvento.EVENTO) {
            System.out.println(nombre + " (Comunicaciones): " + mensaje);
        }
	}
}
