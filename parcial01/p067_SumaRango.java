package parcial01;
// Suma de un rango de numeros

import java.util.Scanner;

public class p067_SumaRango {

    public static float SumaRango(float ini, float fin) {
        float s=0;
        for(float i=ini; i <= fin ;i++)
            s+=i;
        return s;
    }

    public static void main(String[] args) {
        float ii, f, res;
        Scanner obj = new Scanner(System.in);

         System.out.print("\033[H\033[2J\033[3J");
        do {
            System.out.print("Dame inicio : "); ii = obj.nextFloat();
            System.out.print("Dame fin : "); f = obj.nextFloat();
        } while( ii > f);
        res = SumaRango(ii, f);
        System.out.printf("\nLa suma del rango es %.2f",res);
    }
}