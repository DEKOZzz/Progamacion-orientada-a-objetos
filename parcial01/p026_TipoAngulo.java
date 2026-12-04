package parcial01;
import java.util.Scanner;

public class p026_TipoAngulo {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");
        float angulo;
        Scanner obj = new Scanner(System.in);

        System.out.println("Dame un angulo de 0 a 360: "); angulo = obj.nextFloat();
        if (angulo<90)
             System.out.println("Tu angulo es Agudo");
        if (angulo==90) 
            System.out.println("Tu angulo es Recto");
        if (angulo>90 && angulo<180) 
            System.out.println("Tu angulo es obtuso");
        if (angulo==180) 
            System.out.println("Tu angulo es Llano");
        if (angulo>180 && angulo<360) 
            System.out.println("Tu angulo es concavo");
        if (angulo==360)
            System.out.println("Es completo");
        
        System.out.println("Proceso terminado");
    }
}
