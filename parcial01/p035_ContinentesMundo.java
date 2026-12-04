package parcial01;
// p035_ContinentesMundo
// Dado un número entero entre 1 y 6 que corresponde a un continente del mundo, escribir su nombre

import java.util.Scanner;

public class p035_ContinentesMundo {
    public static void main(String[] args) {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.println("Dado un número entero entre 1 y 6 que corresponde a un continente del mundo");

        System.out.print("Dame el numero ? ");
        int n = new Scanner(System.in).nextInt();

        switch (n) {
            case 1: System.out.println("\nAfrica"); break;
            case 2: System.out.println("\nAmerica"); break;
            case 3: System.out.println("\nAntartidida"); break;
            case 4: System.out.println("\nAsia"); break;
            case 5: System.out.println("\nEuropa"); break;
            case 6: System.out.println("\nOceania"); break;
            default:
                System.out.println("\nNumero de continente invalido");
                break;
        }

        System.out.println("\nProceso terminado");
    }
}