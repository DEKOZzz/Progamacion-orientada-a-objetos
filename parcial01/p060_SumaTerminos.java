package parcial01;
import java.util.Scanner;

public class p060_SumaTerminos {
    public static void main(String[] args) {
        int i, j, n;
        float f, r;
        char resp;
        Scanner obj = new Scanner(System.in);

        do {
            System.out.print("\033[H\033[2J\033[3J");

            r = 0;
            System.out.print("Cuantos números ? ");
            n = obj.nextInt();

            // Calcula la suma de los términos 1/1! + 1/2! + 1/3! + ... + 1/n!
            for (i = 1; i <= n; i++) {
                f = 1;
                for (j = 1; j <= i; j++) {
                    f *= j;
                }

                // Imprime el término formateado
                System.out.printf("1/%.2f", f);
                if (i < n) {
                    System.out.print(" + ");
                }

                r += (1 / f);
            }

            System.out.printf(" = %,.4f\n", r);

            System.out.print("\nDeseas continuar (S/N) ? ");
            resp = Character.toUpperCase(obj.next().charAt(0));

        } while (resp != 'N');

        System.out.println("\nProceso terminado ..");
        obj.close();
    }
}