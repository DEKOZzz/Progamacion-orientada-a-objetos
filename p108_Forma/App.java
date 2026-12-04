package p108_Forma;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");
        Circulo circulo = new Circulo("Rojo", 10.3);
        System.out.println(circulo);
        System.out.println("Area Circulo: " + circulo.getArea());

        Triangulo triangulo = new Triangulo("Naranja", 10, 20);
        System.out.println(triangulo);
        System.out.println("Area Triangulo: " + triangulo.getArea());

        ArrayList<Forma> formas = new ArrayList<>();
        formas.add(circulo);
        formas.add(triangulo);
        formas.add(new Circulo("Azul", 33.45));

        System.out.println("\nTodas las formas son:\n");

        for (Forma forma : formas) {
            System.out.println(forma);
            System.out.print("El area del ");
            if (forma instanceof Triangulo) {
                System.out.print("Triangulo es: ");
                System.out.print(forma.getArea());
            } else if (forma instanceof Circulo) {
                System.out.print("Circulo es: ");
                System.out.print(forma.getArea());
            }
            System.out.println("\n");
        }
    }
}
