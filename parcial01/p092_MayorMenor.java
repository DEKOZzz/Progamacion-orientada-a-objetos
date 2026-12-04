package parcial01;
// p092_MayorMenor
import java.util.ArrayList;
import java.util.Scanner;

public class p092_MayorMenor {
    public static void main(String[] args) {
        int n;
        Scanner obj = new Scanner(System.in);
        ArrayList<Integer> numeros = new ArrayList<>();

        // Limpiar pantalla
        System.out.print("\033[H\033[2J\033[3J");

        System.out.print("¿Cuántos números deseas capturar? ");
        n = obj.nextInt();

        if (n <= 0) {
            System.out.println("Debes capturar al menos un número.");
            obj.close();
            return;
        }

        // Captura de datos
        for (int i = 0; i < n; i++) {
            System.out.printf("Número %d: ", i + 1);
            numeros.add(obj.nextInt());
        }

        // Mostrar elementos del arreglo
        System.out.print("\nElementos del arreglo : ");
        for (int num : numeros) {
            System.out.printf("%d ", num);
        }
        System.out.println();

        // Encontrar el número mayor y menor
        int mayor = numeros.get(0);
        int menor = numeros.get(0);

        for (int num : numeros) {
            if (num > mayor) {
                mayor = num;
            }
            if (num < menor) {
                menor = num;
            }
        }

        // Mostrar resultados
        System.out.printf("El número mayor es: %d\n", mayor);
        System.out.printf("El número menor es: %d\n", menor);

        obj.close();
    }
}