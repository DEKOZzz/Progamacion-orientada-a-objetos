package parcial01;
// Imprime la secuencia de términos armónicos y su suma

import java.util.Scanner;

public class p063_SumaTerminos1 {
    public static void main(String[] args) {
        int n;
        double suma = 0.0;
        Scanner obj = new Scanner(System.in);

        System.out.print("\033[H\033[2J\033[3J");
        System.out.print("¿Cuántos términos? ");
        n = obj.nextInt();

        for (int i = 1; i <= n; i++) {
            if (i == 1) {
                System.out.print("1");
            } else {
                System.out.print("+1/" + i);
            }
            suma += 1.0 / i;
        }

        System.out.println("\nSuma " + suma);
    }
}