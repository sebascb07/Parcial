package Strategy;

public class PopularidadStrategy implements Strategy {

    @Override
    public String recomendar() {
        return "Recomendando contenido más popular del momento";
    }
}
