package parcial01;
import java.util.Scanner;

public class p055_SumaParesImpares {
    public static void main(String[] args) {
        int n,s,op;
        Scanner obj = new Scanner(System.in);
        do{
           System.out.print("\033[H\033[2J\033[3J");
           System.out.println("Impares ascendentes.....[1]");
           System.out.println("Pares decentes.........[2]");
           System.out.println("Salir..................[3]");
           System.out.print("Elige?: ");op=obj.nextInt();
           switch (op) {
            case 1:
                s=0;
                System.out.println("Impares ascendentes y su suma");
                System.out.print("Hasta donde?: ");n=obj.nextInt();
                for(int i=1;i<=n;i+=2){
                    System.out.printf("%d ",i);
                    s+=i;
                }
                System.out.printf("\nLa suma de impares es: %d ", s);break;
            case 2:
                s=0;
                System.out.println("Pares descendentes y su suma");
                System.out.print("Hasta donde");n=obj.nextInt();
                n=(n%2==0 ? n:--n);
                for(int i=n; i>=1; i-=2){
                    System.out.printf("%d ",i);
                    s+=i;
                }
                System.out.printf("\nLa suma de impares es: %d",s);
                break;
            case 3:
                System.out.println("Te vas por que quieres nadie te corre");break;
            default:
                System.out.println("Ingresa opciones validas....");
                break;
           }
           System.out.println("Preciona <Enter para continuar>");obj.nextLine();obj.nextLine();
        }while (op!=3);
        System.out.println("Proceso terminado...");
    }
}
