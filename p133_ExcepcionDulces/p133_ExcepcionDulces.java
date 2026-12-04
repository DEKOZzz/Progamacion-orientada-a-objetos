package p133_ExcepcionDulces;

import java.util.InputMismatchException;
import java.util.Scanner;

public class p133_ExcepcionDulces {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        
        try {
            System.out.print("Número de niños en el barrio: ");
            int ninos = entrada.nextInt();
            
            System.out.print("Cantidad de dulces existente: ");
            int dulces = entrada.nextInt();
            
            if (dulces == 0) {
                System.out.println("Si no hay dulces, no puedo repartir dulces");
            } else {
                int porNino = dulces / ninos;
                System.out.println("A cada niño le tocan " + porNino + " dulces.");
            }
        } catch (InputMismatchException e) {
            System.out.println("Los niños y los dulces, deben ser cantidades numéricas");
        } catch (ArithmeticException e) {
            System.out.println("El número de niños no puede ser 0");
        }
    }
}
