package Strategy;

public class EstadoAnimoStrategy implements Strategy {

    @Override
    public String recomendar() {
        return "Recomendando según tu estado de ánimo";
    }
}
