package parcial01;
// Calcula el promedio de tres números usando una función

import java.util.Scanner;

public class p065_PromedioNumeros {
    public static float promedio(float n1, float n2, float n3) {
        float suma;
        suma = n1 + n2 + n3;
        return suma/4;
    }

    public static void main(String[] args) {
        float n11, n2, n3, prom;
        Scanner obj = new Scanner(System.in);

         System.out.print("\033[H\033[2J\033[3J");
        System.out.print("Dame número 1 : "); n11 = obj.nextFloat();
        System.out.print("Dame número 2 : "); n2 = obj.nextFloat();
        System.out.print("Dame número 3 : "); n3 = obj.nextFloat();

        prom = promedio(n11, n2, n3);

        System.out.printf("\nEl promedio es %.2f", prom);
    }
}