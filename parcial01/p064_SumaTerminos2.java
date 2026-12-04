package parcial01;
// Imprime la secuencia de repetición del número 1 y su suma

import java.util.Scanner;

public class p064_SumaTerminos2 {
    public static void main(String[] args) {
        int n;
        long termino = 0;
        long suma = 0;
        Scanner obj = new Scanner(System.in);

        System.out.print("\033[H\033[2J\033[3J");
        System.out.print("¿Cuántos términos? ");
        n = obj.nextInt();

        for (int i = 1; i <= n; i++) {
            termino = termino * 10 + 1;
            if (i == 1) {
                System.out.print(termino);
            } else {
                System.out.print("+" + termino);
            }
            suma += termino;
        }

        System.out.println("\nsuma " + suma);
    }
}