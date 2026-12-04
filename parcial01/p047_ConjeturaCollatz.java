package parcial01;
//LA conjetura de collatz con un ciclo while 
//Si n es par (n/2), si es impar (3n+1) hasta que n sea 1
import java.util.Scanner;

public class p047_ConjeturaCollatz {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);

        System.out.print("\033[H\033[2J\033[3J");
        System.out.println("Calcule la conjetira de collatz");
        System.out.print("Dame n?: ");int n = obj.nextInt();
        do{
            System.out.printf("%d ",n);
            if (n%2==0)
                n = n/2;
            else
                n=n*3+1;            
        }while(n!=1);
        System.out.printf("%d ",n);
    }
}
