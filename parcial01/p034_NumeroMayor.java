package parcial01;
// p034_NumeroMayor
// Dados tres números enteros, verificar cual es el mayor.
// 100 70 80  70 100 80  70 80 100  100 100 100

import java.util.Scanner;

public class p034_NumeroMayor {
    public static void main(String[] args) {
        int n1, n2, n3;
        Scanner obj = new Scanner(System.in);

        System.out.print("\033[H\033[2J\033[3J");

        System.out.println("Dados tres números enteros, verificar cual es el mayor.\n");
        System.out.print("Dame el numero 1 ? "); n1 = obj.nextInt();
        System.out.print("Dame el numero 2 ? "); n2 = obj.nextInt();
        System.out.print("Dame el numero 3 ? "); n3 = obj.nextInt();

        if( n1>n2 && n1>n3 )
            System.out.println("El mayo es el 1");
        if( n2>n1 && n2>n3 )
            System.out.println("El mayo es el 2");
        if( n3>n1 && n3>n2 )
            System.out.println("El mayo es el 3");
        if( n1==n2 && n2==n3 && n3==n1 )
            System.out.println("Son Iguales");

        System.out.println("\nProceso terminado");
    }
}