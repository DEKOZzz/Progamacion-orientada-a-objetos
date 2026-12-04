package p099_Rectangulo;

public class App {
    public static void main(String[] args) {
        Rectangulo r1 = new Rectangulo(1.2f, 3.4f);
        Rectangulo r2 = new Rectangulo();
        Rectangulo r3 = new Rectangulo(5.6f, 7.8f);

        System.out.println(r1);
        System.out.println(r2);
        System.out.println(r3);

        System.out.println("Longitud : " + r3.getLargo());
        System.out.println("Ancho " + r3.getAncho());
        System.out.println("area is: " + String.format("%.2f", r3.calcularArea()));
        System.out.println("perimeter is: " + String.format("%.2f", r3.calcularPerimetro()));
    }
}
