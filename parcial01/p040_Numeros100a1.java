package parcial01;
import java.util.Scanner;

public class p040_Numeros100a1 {
    public static void main(String[] args) {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.println("Imprime los numeros del 100 al 1");

        System.out.print("Desde donde? : ");
        int n = new Scanner(System.in).nextInt();
        System.out.print("Decende de ?: ");
        int m = new Scanner(System.in).nextInt();

        int c=n;
        while (c>=1){
            System.out.print(c+" ");
            c-=m;
        }
        System.out.println("Ya sali y la c = "+c+" :" +(c>=1));
    }
}
