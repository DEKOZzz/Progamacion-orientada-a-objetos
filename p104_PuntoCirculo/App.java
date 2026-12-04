package p104_PuntoCirculo;

public class App {
    public static void main(String[] args) {
    System.out.println("\033[H\033[2J\033[3J");

        Circulo circulo1 = new Circulo(new Punto(5, 8), 6.0);
        Circulo circulo2 = new Circulo(new Punto(30, 46), 2.0);

        System.out.println(circulo1);
        System.out.println(circulo2);
        System.out.printf("%-28s: %s%n", "Circulo 1 Area", circulo1.getArea());
        System.out.printf("%-28s: %s%n", "Circulo 1 Circunferencia", circulo1.getCircunferencia());
        System.out.printf("%-28s: %s%n", "Circulo 1 Centro", circulo1.getCentro());
        System.out.printf("%-28s: %s%n", "Distancia a Circulo 2",
                circulo1.getCentro().getDistancia(circulo2.getCentro()));

        
        
    }
}
