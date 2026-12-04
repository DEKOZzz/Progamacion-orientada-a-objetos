package parcial01;
import java.util.Scanner;

public class p051_SerieFibonacci {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        int n, i, a, b, c;
        char resp;

        do {
            System.out.print("\033[H\033[2J\033[3J"); // Limpia pantalla
            
            System.out.print(">>> ¿Número de términos que deseas imprimir?: ");
            n = obj.nextInt();

            System.out.println("Los primeros " + n + " términos de la sucesión Fibonacci son:");

            // Variables para generar la serie
            a = 0;
            b = 1;

            for (i = 1; i <= n; i++) {
                System.out.print(a + " ");
                c = a + b;
                a = b;
                b = c;
            }

            System.out.println(); // Salto de línea al terminar la serie

            System.out.print("¿Deseas continuar (S/N)? ");
            resp = Character.toUpperCase(obj.next().charAt(0));

        } while (resp != 'N');

        System.out.println("\nProceso terminado...");
        obj.close();
    }
}
