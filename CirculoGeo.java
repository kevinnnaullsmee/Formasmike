public class CirculoGeo extends Forma {
    private final double radio;

    public CirculoGeo(double radio) {
        super("Círculo");
        if (radio <= 0) {
            throw new IllegalArgumentException("El radio debe ser positivo");
        }
        this.radio = radio;
    }

    public double obtenerRadio() { return radio; }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }

    @Override
    public double calcularPerimetro() {
        return 2 * Math.PI * radio;
    }
}
