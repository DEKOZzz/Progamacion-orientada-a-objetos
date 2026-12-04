package parcial01;
import java.util.ArrayList;
import java.util.Scanner;

public class p091_MayoresPromedio {
    public static void main(String[] args) {
        int n;
        float suma = 0, promedio = 0;
        Scanner obj = new Scanner(System.in);
        ArrayList<Float> califs = new ArrayList<>();

        System.out.print("\033[H\033[2J\033[3J");

        System.out.print("¿Cuántas calificaciones deseas capturar? ");
        n = obj.nextInt();

        if (n <= 0) {
            System.out.println("Debes procesar al menos una calificación.");
            obj.close();
            return;
        }

        for (int i = 0; i < n; i++) {
            System.out.printf("Calificación %d: ", i + 1);
            califs.add(obj.nextFloat());
        }

        System.out.print("\nElementos del arreglo : ");
        for (float cal : califs) {
            System.out.printf("%.1f ", cal);
            suma += cal;
        }

        promedio = suma / califs.size();

        System.out.printf("\nSuma: %.1f", suma);
        System.out.printf("\nPromedio: %.1f\n", promedio);

        int numerosmayores = 0;
        System.out.print("Elementos mayores al promedio: ");
        for (float t : califs) {
            if (t > promedio) {
                System.out.printf("%.1f ", t); // Imprime el elemento 't'
                numerosmayores++;
            }
        }        
        System.out.println("\nTotal de elementos mayores al promedio: " + numerosmayores);

        obj.close();
    }
}