package p110_FormaV2;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        Circulo circulo1 = new Circulo("Rojo", true, 10.23);
        Circulo circulo2 = new Circulo("Verde", false, 99.12);
        Rectangulo rectangulo1 = new Rectangulo("Amarillo", false, 10.0, 20.0);
        Rectangulo rectangulo2 = new Rectangulo("Azul", true, 15.0, 44.0);

        ArrayList<Forma> formas = new ArrayList<>();
        formas.add(circulo1);
        formas.add(circulo2);
        formas.add(rectangulo1);
        formas.add(rectangulo2);

        System.out.println("Todas las formas :");
        for (Forma forma : formas) {
            System.out.println(forma);
        }

        System.out.println("Calculando áreas y perímetros de las figuras:");

        double totalAreas = 0;
        double totalPerimetros = 0;

        for (Forma forma : formas) {
            if (forma instanceof Circulo) {
                System.out.println("La forma es un Círculo");
            } else if (forma instanceof Rectangulo) {
                System.out.println("La forma es un Rectángulo");
            }

            double area = forma.getArea();
            double perimetro = forma.getPerimetro();
            totalAreas += area;
            totalPerimetros += perimetro;

            System.out.println("El área es : " + area);
            System.out.println("El perímetro es : " + perimetro);
        }

        System.out.println("\nEl total de áreas es : " + totalAreas);
        System.out.println("El total de perímetros es : " + totalPerimetros);
    }
}
