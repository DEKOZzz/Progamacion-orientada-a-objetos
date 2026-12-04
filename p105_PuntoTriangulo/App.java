package p105_PuntoTriangulo;

public class App {
    public static void main(String[] args) {
    System.out.println("\033[H\033[2J\033[3J");

    Triangulo triangulo1 = new Triangulo(
        new Punto(5, 5),
        new Punto(15, 15),
        new Punto(5, 25));

    Triangulo triangulo2 = new Triangulo();
    triangulo2.setV1(new Punto(15, 5));
    triangulo2.setV2(new Punto(15, 15));
    triangulo2.setV3(new Punto(5, 25));

    System.out.println(triangulo1);
    System.out.println();
    System.out.println(triangulo2);
    System.out.println();
    System.out.printf("%-27s: %s%n", "Triangulo 1 - Vertice 1", triangulo1.getV1());
    System.out.printf("%-27s: %s%n", "Triangulo 1 - Vertice 2", triangulo1.getV2());
    System.out.printf("%-27s: %s%n", "Triangulo 1 - Vertice 3", triangulo1.getV3());
    System.out.printf("%-27s: %s%n", "Triangulo 1 - Perimetro", triangulo1.getPerimetro());
    System.out.printf("%-27s: %s%n", "Triangulo 1 - Tipo", triangulo1.getTipo());
    }
}
