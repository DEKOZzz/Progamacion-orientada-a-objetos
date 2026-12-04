package parcial01;
// p036_CompraPizza
// Calcula el precio final de una pizza

import java.util.Scanner;

public class p036_CompraPizza {
    public static void main(String[] args) {
        char tamaño;
        int cantidad;
        float precio=0, total=0, desc=0;
        Scanner obj = new Scanner(System.in);
        System.out.print("\033[H\033[2J\033[3J");
        System.out.println("\nPizzeria la Barroca\n");

        System.out.print("Tamaño : [C]hica-$5 , [M]ediana-$10, [G]rande-$20 ? ");
        tamaño = Character.toUpperCase( obj.next().charAt(0) );
        System.out.print("Cantidad ? ");
        cantidad = obj.nextInt();

        switch (tamaño) {
            case 'C': precio = 5; break;
            case 'M': precio = 10; break;
            case 'G': precio = 20; break;
            default:
                System.out.println("\nTamaño invalido");
                break;
        }

        if(precio==0)
            System.out.println("\nNo se pude procesar la compra");
        else {
            total = cantidad * precio;
            if(total>=2000) { desc = total * 0.15f; total = total - desc; }
            System.out.printf("\nDescuento=%f\nTotal = %f", desc,total);
        }

        System.out.println("\n\nProceso terminado");
    }
}