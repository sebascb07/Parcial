package observers;
import subject.TipoEvento;

public interface Observer {
	public void update(TipoEvento tipo, String mensjaeEvento);

}
