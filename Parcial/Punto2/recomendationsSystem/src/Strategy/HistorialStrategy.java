package Strategy;

public class HistorialStrategy implements Strategy {

    @Override
    public String recomendar() {
        return "Recomendando basado en tu historial de contenido";
    }
}