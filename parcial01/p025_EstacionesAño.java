package parcial01;
import java.util.Scanner;

public class p025_EstacionesAño {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");
        int estacion;
        Scanner obj = new Scanner(System.in);
        System.out.println("Muestra la estacion del año base al numero");
        System.out.println("[1 a 4]");estacion=obj.nextInt();

        if(estacion==1) System.out.println("Es Primavera");
        if(estacion==2) System.out.println("Es Verano");
        if(estacion==3) System.out.println("Es Otoño");
        if(estacion==4) System.out.println("Es Invierno");
        System.out.println("Proceso terminado");
    }   
}
