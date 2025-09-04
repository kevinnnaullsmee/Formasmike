public abstract class Forma {
    private final String nombre;

    public Forma(String nombre) {
        this.nombre = nombre;
    }

    public String obtenerNombre() {
        return nombre;
    }

    public abstract double calcularArea();
    public abstract double calcularPerimetro();
}
