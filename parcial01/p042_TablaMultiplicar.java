package parcial01;
// impime la tabla de multiplicar 1 del 1 al 10
import java.util.Scanner;

public class p042_TablaMultiplicar {
    public static void main(String[] args) {
        System.out.print("\033[H\033[2J\033[3J");

        Scanner obj = new Scanner(System.in);
        int tabla, terminar;

        System.out.println("Imprime la tabla de multiplicar 1 de 1 al 10");
        System.out.print("Ingresa la tabla que quieres multiplicar: ");tabla=obj.nextInt();
        System.out.print("Hasta donde quieres que termine? : ");terminar=obj.nextInt();

        int c=1;

        while(c<=terminar){
            System.out.printf("%d * %d = %d\n", tabla,c, tabla*c);
            c++;
        }    
    }
}
