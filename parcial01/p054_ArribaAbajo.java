package parcial01;
import java.util.Scanner;

public class p054_ArribaAbajo {
    public static void main(String[] args) {
        int n,op;
        Scanner obj = new Scanner(System.in);
        do{
            System.out.print("\033[H\033[2J\033[3J");
            System.out.println("Numeros de 1 a n...[1]");
            System.out.println("Numeros de n a 1...[2]");
            System.out.println("salir..............[3]");
            System.out.print("Elige?: ");op = obj.nextInt();
            switch (op) {
                case 1:
                    System.out.print("Hasta donde?: ");n=obj.nextInt();
                    for(int i=1;i<=n;i++)
                        System.out.printf("%d ",i);                    
                    break;
                case 2:
                    System.out.print("Dosde donde?: ");n=obj.nextInt();
                    for(int i=n;i>=1;i--)
                        System.out.printf("%d \n",i);                    
                    break;
                case 3:
                   System.out.println("Re vas por que quieres nadie te corre");             
                    break;        
                default:
                    System.out.println("Ingrese opciones validas");
                    break;
            }
            System.out.print("\nPreciona <Enter> para continuar");obj.nextLine();obj.nextLine();
        }while (op!=3);
        System.out.println("Proceso termiando...");
    }
}

