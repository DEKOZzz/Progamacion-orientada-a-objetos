package parcial01;
import java.util.ArrayList;
import java.util.List;

public class p086_ArregloMostrar {
    static void Mostrar(ArrayList<Integer> a) {
        for (int i = 0; i < a.size(); i++)
            System.out.print(a.get(i) + " ");
    }

    static void Cuadrado(ArrayList<Integer> a) {
        for (int i = 0; i < a.size(); i++)
            a.set(i, a.get(i) * a.get(i));
    }

    public static void main(String[] args) {
        ArrayList<Integer> A = new ArrayList<>(List.of(2, 4, 6, 8, 3, 5, 7));

        System.out.print("\033[H\033[2J\033[3J");
        System.out.println("Elementos de la lista A ");
        Mostrar(A);
        System.out.println("\nElementos de la lista A al cuadrado ");
        Cuadrado(A);
        Mostrar(A);
    }
}