package parcial01;
import java.util.Scanner;

public class p021_VerificaNumero {
    public static void main(String[] args) {
        float num;
        System.out.println("\033[H\033[2J\033[3J");

        try (Scanner obj = new Scanner(System.in)) {
            System.out.println("Dame el numero que quieres verificar : "); num = obj.nextFloat();
        }

        if (num<0) System.out.println("El numero es menor a cero");
        if (num>0) System.out.println("El numero es mayor a cero");
        if (num==0) System.out.println("El numero es cero");

        System.out.println("Gracias por utilizar mi programa");
    }
}
