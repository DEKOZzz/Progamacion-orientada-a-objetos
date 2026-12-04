package parcial01;
import java.util.Scanner;

public class p073_Factorial {
    public static double Factorial(int n){
        double f=1;
        for (int i=1;i<=n;i++)
            f=f*i;
            return f;
    }
    public static void main(String[] args) {
        System.out.print("\033[H\033[2J\033[3J");
        System.out.print("Dame un numero?: ");
        int n = new Scanner(System.in).nextInt();

        System.out.printf("\n El factorial es %d es %.0f", n, Factorial(n));
    }
}
