package parcial01;
// p093_ParesImpares
import java.util.ArrayList;
import java.util.Random;

public class p093_ParesImpares {
    public static void main(String[] args) {
        final int MAX = 100;
        ArrayList<Integer> a = new ArrayList<>();
        ArrayList<Integer> pares = new ArrayList<>();
        ArrayList<Integer> impares = new ArrayList<>();
        Random rnd = new Random();

        // Limpiar pantalla
        System.out.print("\033[H\033[2J\033[3J");

        // Rellenar el arreglo a con 100 números aleatorios entre 0 y 20
        for (int i = 0; i < MAX; i++) {
            a.add(rnd.nextInt(21));
        }

        System.out.println("--- p093_ParesImpares ---");

        // Mostrar todos los elementos del arreglo a[]
        System.out.println("Elementos del arreglo a[]:");
        for (int num : a) {
            System.out.printf("%d ", num);
        }
        System.out.println();

        // Clasificar números en pares e impares
        for (int num : a) {
            if (num % 2 == 0) {
                pares.add(num);
            } else {
                impares.add(num);
            }
        }

        // Mostrar los elementos pares
        System.out.println("Elementos pares:");
        for (int num : pares) {
            System.out.printf("%d ", num);
        }
        System.out.println();

        // Mostrar los elementos impares
        System.out.println("Elementos impares:");
        for (int num : impares) {
            System.out.printf("%d ", num);
        }
        System.out.println();

        // Mostrar conteo total
        System.out.println("Cantidad de pares: " + pares.size());
        System.out.println("Cantidad de impares: " + impares.size());
    }
}