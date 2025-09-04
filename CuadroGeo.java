public class CuadroGeo extends Forma {
    private final double lado;

    public CuadroGeo(double lado) {
        super("Cuadrado");
        if (lado <= 0) {
            throw new IllegalArgumentException("El lado debe ser mayor que cero");
        }
        this.lado = lado;
    }

    public double obtenerLado() { return lado; }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public double calcularPerimetro() {
        return 4 * lado;
    }
}
