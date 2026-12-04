package parcial01;
import java.util.Scanner;

public class p070_MayorTresNumeros {
    public static float Mayor(float n1,float n2,float n3){
        float may=0;
        if(n1>n2 && n2>n3) may=n1;
        else if(n2>n1 && n2>n3)may=n2;
        else if(n3>n1 && n3>n2)may=n3;
        return may;
    }
    public static void main(String[] args) {
        float n1,n2,n3;
        Scanner obj = new Scanner(System.in);

        System.out.print("\033[H\033[2J\033[3J");
        System.out.print("Dame 3 numeros separados por un espacio ? ");
        n1= obj.nextFloat();n2= obj.nextFloat();n3= obj.nextFloat(); 
        System.out.printf("El mayor der los numeros es: %.2f", Mayor(n1, n2, n3));
    }
}
