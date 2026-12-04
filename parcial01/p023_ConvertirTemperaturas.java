package parcial01;
import java.util.Scanner;

public class p023_ConvertirTemperaturas {
    public static void main(String[] args) {System
        .out.println("\033[H\033[2J\033[3J");
        float temperatura, resueltado;
        int hacer;

        Scanner obj = new Scanner(System.in);

        System.out.println("Convertir temperatura");
        System.out.println("Ingresa la temperatura que quieres convertir");
        System.out.println("[1] celcuis a farenheit");
        System.out.println("[2] farenheit a celcuis ");
        System.out.print("Elige una opcion ?: ");hacer=obj.nextInt();

        if (hacer==1) {
            System.out.println("convirtiendo de celcius a farenheit");
            System.out.print("Dame los grados celcuis: ");temperatura=obj.nextFloat();
            resueltado= (temperatura *9/5)+32;
            System.out.printf("\n%.2f grados celcuis, equivale a %.2f grados farenheit", temperatura, resueltado);
        } else {
            System.out.println("convirtiendo de farenheit a celcuis");
            System.out.print("Dame los grados farenheit: ");temperatura=obj.nextFloat();
            resueltado= (temperatura-32)*5/9;
            System.out.printf("\n%.2f grados farenheit, equivale a %.2f grados celcuis", temperatura, resueltado);
        }
            
    }
}
