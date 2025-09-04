public class AppFormas {
    public static void main(String[] args) {
        Forma f1 = new TrianguloGeo(3, 4, 5);
        Forma f2 = new CirculoGeo(7);
        Forma f3 = new CuadroGeo(6);

        Forma[] listaFormas = {f1, f2, f3};

        for (Forma f : listaFormas) {
            System.out.println("Figura: " + f.obtenerNombre());
            System.out.println("Área: " + f.calcularArea());
            System.out.println("Perímetro: " + f.calcularPerimetro());
            System.out.println("-------------------------");
        }
    }
}
