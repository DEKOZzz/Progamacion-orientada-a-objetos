package parcial01;
//p078_SumaMultiplos
// funcion que recibe tres parametros: dos numeros que corresponden a un rango (ini, fin)
// otro numero constante que es 3 o 4 y regresa la suma de los multiplos de 3 o 4

import java.util.Scanner;

public class p078_SumaMultiplos {
    public static int sumamultiplos(int ini, int fin, int m) {
        int suma = 0;
        for (int i = ini; i <= fin; i++) {
            if (i % m == 0) {
                System.out.printf("%d ", i);
                suma += i;
            }
        }
        return suma;
    }

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.print("\033[H\033[2J\033[3J");

        System.out.print("Dame valor inicial?: ");
        int ini = obj.nextInt();
        System.out.print("Dame valor final?: ");
        int fin = obj.nextInt();
        System.out.print("Dame los multiplos?: ");
        int m = obj.nextInt();

        System.out.print("Los multiplos son: ");
        int suma = sumamultiplos(ini, fin, m);

        System.out.println("\nLa suma es: " + suma);
        obj.close();
    }
}