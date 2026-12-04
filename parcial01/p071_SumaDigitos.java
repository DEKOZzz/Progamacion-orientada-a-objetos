package parcial01;
import java.util.Scanner;

public class p071_SumaDigitos {
    public static int p071_SumaDigitos(int n){
        int suma=0, digito;
        while(n!=0){
            digito = n % 10;
            n = n / 10;
            suma +=digito;
        }
        return suma;
    }
    public static void main(String[] args) {
        int numero;
        Scanner obj = new Scanner(System.in);
        System.out.print("\033[H\033[2J\033[3J");
        System.out.print("Dame un numero ?: ");numero = obj.nextInt();

        System.out.printf("La suma de los dijitos es : %d", p071_SumaDigitos(numero));
    }
}
