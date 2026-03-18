package context;
import Strategy.Strategy;
public class Usuario {

    private String nombre;
    private Strategy estrategia;

    public Usuario(String nombre, Strategy estrategia) {
        this.nombre = nombre;
        this.estrategia = estrategia;
    }

    public void setEstrategia(Strategy estrategia) {
        this.estrategia = estrategia;
    }

    public void mostrarRecomendacion() {
        System.out.println(nombre + ": " + estrategia.recomendar());
    }
}
