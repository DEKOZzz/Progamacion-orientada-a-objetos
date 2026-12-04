package parcial01;

import java.util.Scanner;

public class p031_NumerosRomanos {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");
        Scanner obj = new Scanner (System.in);

        int numero;
        System.out.println("Dame un numero entre 1-10: "); numero = obj.nextInt();

        switch (numero) {
            case 1:
                System.out.println("El numero romano para el 1 es I");
                break;
            case 2:
                System.out.println("El numero romano para el 2 es II");
                break;
            case 3:
                System.out.println("El numero romano para el 3 es III");
                break;
            case 4:
                System.out.println("El numero romano para el 4 es IV");
                break;
            case 5:
                System.out.println("El numero romano para el 5 es V");
                break;
            case 6:
                System.out.println("El numero romano para el 6 es VI");
                break;
            case 7:
                System.out.println("El numero romano para el 7 es VII");
                break;
            case 8:
                System.out.println("El numero romano para el 8 es VIII");
                break;
            case 9:
                System.out.println("El numero romano para el 9 es IX");
                break;
            case 10:
                System.out.println("El numero romano para el 10 es X");
                break;
        
            default:
                System.out.println("Opcion no valida");
                break;
        }
        System.out.println("Proceso termiando ...");
    }
}
