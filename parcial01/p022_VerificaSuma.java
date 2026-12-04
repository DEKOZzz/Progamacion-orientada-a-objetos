package parcial01;
import java.util.Scanner;

public class p022_VerificaSuma {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");

        int num1,num2,num3;

        Scanner obj = new Scanner(System.in);

        System.out.print("Ingresa el primer numero: ");num1=obj.nextInt();
        System.out.print("Ingresa el segundo numero: ");num2=obj.nextInt();
        System.out.print("Ingresa el resueltado de la suma ");num3=obj.nextInt();

        if (num1+num2==num3) 
            System.out.println("La suma de los dos primeros numeros es igual al tercero");
        else
            System.out.println("la suma de los dos numeros son distintos al tercero");
            System.out.println("Gracias por usar el programa");
    }
}
