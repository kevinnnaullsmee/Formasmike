public class TrianguloGeo extends Forma {
    private final double lado1, lado2, lado3;

    public TrianguloGeo(double lado1, double lado2, double lado3) {
        super("Triángulo");
        
        if (lado1 <= 0 || lado2 <= 0 || lado3 <= 0) {
            throw new IllegalArgumentException("Los lados deben ser mayores a 0");
        }
        if ((lado1 + lado2 <= lado3) || (lado1 + lado3 <= lado2) || (lado2 + lado3 <= lado1)) {
            throw new IllegalArgumentException("Los lados no cumplen con la desigualdad triangular");
        }

        this.lado1 = lado1;
        this.lado2 = lado2;
        this.lado3 = lado3;
    }

    public double obtenerLado1() { return lado1; }
    public double obtenerLado2() { return lado2; }
    public double obtenerLado3() { return lado3; }

    @Override
    public double calcularArea() {
        double s = (lado1 + lado2 + lado3) / 2.0;
        return Math.sqrt(s * (s - lado1) * (s - lado2) * (s - lado3));
    }

    @Override
    public double calcularPerimetro() {
        return lado1 + lado2 + lado3;
    }
}
