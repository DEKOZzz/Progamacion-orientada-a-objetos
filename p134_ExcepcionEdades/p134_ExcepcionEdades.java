package p134_ExcepcionEdades;

import java.util.InputMismatchException;
import java.util.Scanner;

public class p134_ExcepcionEdades {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int[] edades = new int[5];
        
        System.out.println("# Captura las edades de 5 personas:");
        int i = 0;
        while (i < 5) {
            try {
                System.out.print("Edad persona " + (i + 1) + ": ");
                edades[i] = entrada.nextInt();
                i++;
            } catch (InputMismatchException e) {
                System.out.println("Introduce un número entero");
                entrada.next(); // Limpiar el buffer de entrada
            }
        }
        
        System.out.println("# Captura terminada las edades son:");
        for (int edad : edades) {
            System.out.print(edad + " ");
        }
        System.out.println();
    }
}
