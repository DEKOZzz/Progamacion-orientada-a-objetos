package parcial01;
import java.util.Scanner;

public class p053_NumerosNa1 {
       public static void main(String[] args) {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.println("Imprime los numero del 1 al 100");
        Scanner obj = new Scanner(System.in);
        System.out.print("desde donde?: ");int n= obj.nextInt();
        System.out.print("decrementos?: ");int m= obj.nextInt();
        for (int x =n; x >= 1; x-=m){
            System.out.println(x);
        }
        System.out.println("Proceso terminado...");
    }
}
