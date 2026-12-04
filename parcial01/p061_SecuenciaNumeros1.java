package parcial01;
// Imprime una secuencia de números repetidos por renglón

import java.util.Scanner;

public class p061_SecuenciaNumeros1 {
    public static void main(String[] args) {
        int n;
        Scanner obj = new Scanner(System.in);

         System.out.print("\033[H\033[2J\033[3J");
        System.out.print("¿Cuántos renglones? ");
        n = obj.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= i; j++) {
                System.out.print(i + " ");
            }
            System.out.println();
        }
    }
}