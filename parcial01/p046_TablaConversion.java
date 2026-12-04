package parcial01;
//Imprime una tabla de peso a dolar de inicio a fin

import java.net.Socket;
import java.util.Scanner;

public class p046_TablaConversion {
    public static void main(String[] args) {
        float tc=17.03f;
        float ini=0,fin=0;
        char r;
        do{
            Scanner obj = new Scanner(System.in);
            System.out.print("\033[H\033[2J\033[3J");
            System.out.println("Convercion de peso a dolar, Tipo de cambio: "+tc);
            System.out.println("Valor inicial: ");ini = obj.nextFloat();
            System.out.println("Valor final: ");fin = obj.nextFloat();
            if(ini>fin){System.out.println("Valores no aptos intenta de nuevo");break;}
            float c= ini;
            while (c<=fin) {
                System.out.printf("%5.2f - %,3.2f\n",c, c/tc);
                c++;
            }
            System.out.println("Deseas continuar (S/N)?: ");
            r=Character.toUpperCase(obj.next().charAt(0));
        }while (r!= 'N');   //REPITE HASTA QUE LA RESPUESTA SEA N
        System.out.println("Proceso terminado...");

    }
}
