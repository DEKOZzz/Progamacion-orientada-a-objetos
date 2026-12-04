package parcial01;

import java.util.Scanner;

public class p013_VolumenCilindro {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");

        float radio, altura, volumen;

        Scanner obj = new Scanner(System.in);

        System.out.println("Dame el valor del radio : "); radio = obj.nextFloat();
        System.out.println("Dame el valor de la altura : "); altura = obj.nextFloat();
        obj.close();

        volumen = (float)Math.PI*((radio*radio)*altura);

        System.out.println("El volumen del cilindro es : "+volumen);

    }
}

