package parcial01;

import java.util.Scanner;

public class p012_ConvertirTemperatura {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");

        float fahrenheit, celcuis;

        try (Scanner obj = new Scanner(System.in)) {
            System.out.println("Daem la temperatura en grados Faherenheit: "); fahrenheit = obj.nextFloat();
        }

        celcuis =(float) ((fahrenheit-32)*(5.0/9.0));

        System.out.println("La temperatura en grados celcuis es : "+ celcuis);
    }
}
