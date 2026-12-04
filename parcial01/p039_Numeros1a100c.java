package parcial01;
import java.util.Scanner;

public class p039_Numeros1a100c {
    public static void main(String[] args) {
        System.out.print("\033[H\033[2J\033[3J");
        
        int c, i=1, a;

        Scanner obj = new Scanner(System.in);

        System.out.print("Ingresa hasta donde quieres que termine: ");c=obj.nextInt();
        System.out.print("De cuanto quiere que aumente? :");a=obj.nextInt();
        while (i<=c){
            System.out.println(i+" ");
            i+=a;
        }
    }
}
