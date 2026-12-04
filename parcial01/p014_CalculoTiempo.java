package parcial01;

import java.util.Scanner;

public class p014_CalculoTiempo {
    public static void main(String[] args) {

        System.out.println("\033[H\033[2J\033[3J");

        float horas, dias, minutos, segundos;

        Scanner obj = new Scanner(System.in);

        try {
            System.out.println("Dame la cantidad de horas que quieres convetir : "); horas = obj.nextFloat();

        dias = horas/24;
        minutos = horas*60;
        segundos = horas*3600;

        System.out.println("La cantidad de dias es : "+dias);
        System.out.println("La cantidad de minutos es : "+minutos);
        System.out.println("La cantidad de segundos es : "+segundos);

        } catch (Exception e) {
            System.out.println("Debes ingresar un número válido.");
        } finally {
            obj.close();
        }
    }
}

