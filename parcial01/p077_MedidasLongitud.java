package parcial01;
// p077_MedidasLongitud
// Dos funciones, una convierte pulgadas a centrimetros (pulgadas *2.54)
// La otra funcion, convierte metro a pie (metro * 3.281f )

import java.util.Scanner;

public class p077_MedidasLongitud {
    // Convierte pulgadas a centímetros.
    public static float pulgadascentimetros(float pulgadas) {
        return pulgadas * 2.54f;
    }

    // Convierte metros a pies.
    public static float metrospies(float metro) {
        return metro * 3.281f;
    }

    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("[1] pulgadas a centímetros");
        System.out.println("[2] metros a pies");
        System.out.print("Elige: ");
        int op = obj.nextInt();

        switch (op) {
            case 1:
                System.out.print("Dame las pulgadas: ");
                float pulgadas = obj.nextFloat();
                System.out.println("Los centímetros son: " + pulgadascentimetros(pulgadas));
                break;
            case 2:
                System.out.print("Dame los metros: ");
                float metros = obj.nextFloat();
                System.out.println("Los pies son: " + metrospies(metros));
                break;
            default:
                System.out.println("Opción no válida.");
                break;
        }
        obj.close();
    }
}
