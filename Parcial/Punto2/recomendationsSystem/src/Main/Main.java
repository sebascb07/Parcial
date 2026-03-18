package Main;

import context.Usuario;
import Strategy.*;

public class Main {
    public static void main(String[] args) {

        Usuario usuario1 = new Usuario("Bocanegra", new HistorialStrategy());
        Usuario usuario2 = new Usuario("javier", new EstadoAnimoStrategy());
        usuario1.mostrarRecomendacion();
        usuario2.mostrarRecomendacion();

        usuario1.setEstrategia(new PopularidadStrategy());
        usuario1.mostrarRecomendacion();
        
        usuario2.setEstrategia(new HistorialStrategy());
        usuario2.mostrarRecomendacion();
        
        usuario1.setEstrategia(new EstadoAnimoStrategy());
        usuario1.mostrarRecomendacion();

        usuario2.setEstrategia(new TiempoStrategy());
        usuario2.mostrarRecomendacion();
        
        usuario1.setEstrategia(new TiempoStrategy());
        usuario1.mostrarRecomendacion();
    }
}