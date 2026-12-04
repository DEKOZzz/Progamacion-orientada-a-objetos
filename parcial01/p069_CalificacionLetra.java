package parcial01;
// Calificación con letra

import java.util.Scanner;

public class p069_CalificacionLetra {

    public static char CalifLetra(float cal) {
        char letra=' ';
        if(cal>=90&&cal<=100)
            letra='A';
        else if(cal>=80&&cal<90)
            letra='B';
        else if(cal>=70&&cal<80)
            letra='C';
        else if(cal>=60&&cal<70)
            letra='D';
        else if(cal>=0&&cal<60)
            letra='F';
        return letra;
    }

    public static void main(String[] args) {
        float cala;
        char letra;

         System.out.print("\033[H\033[2J\033[3J");
        do {
            System.out.print("Dame tu calificacion (0-100) ? ");
            cala = new Scanner(System.in).nextFloat();
        } while(cala<0 || cala>100);
        letra = CalifLetra(cala);
        System.out.printf("\nTu calificacion de %.2f en letra es %c", cala,letra);
    }
}