package parcial01;

import java.util.Scanner;

public class p015_ConvertirADolares {
    public static void main(String[] args) {

        System.out.println("\033[H\033[2J\033[3J");


        Scanner obj = new Scanner(System.in);

        float pesos, dolares,convetir;
        System.out.println("Dame la cantidad de pesos : "); pesos = obj.nextFloat();
        System.out.println("Dame la cotizacion del dolar : "); dolares = obj.nextFloat();

        convetir = pesos/dolares;

        System.out.println("La cantidad de pesos equivale a : "+ convetir +" dolares");

        obj.close();
    }
}

