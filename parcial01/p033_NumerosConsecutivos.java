package parcial01;
import java.util.Scanner;

public class p033_NumerosConsecutivos {
    public static void main(String[] args) {
        // Declaracion de variables
        int n1, n2, n3;
        Scanner obj = new Scanner(System.in);

        System.out.print("\033[H\033[2J\033[3J");

        // Entrada
        System.out.println("Dados tres números enteros, verificar si son consecutivos\n");
        System.out.print("Dame el numero 1 ? "); n1 = obj.nextInt();
        System.out.print("Dame el numero 2 ? "); n2 = obj.nextInt();
        System.out.print("Dame el numero 3 ? "); n3 = obj.nextInt();

        // Proceso y salida
        if(n3-n2==1 && n2-n1==1)
            System.out.println("\nLos números SON consecutivos");
        else
            System.out.println("\nLos números NO consecutivos");

        System.out.println("\nProceso terminado");
    }
}
