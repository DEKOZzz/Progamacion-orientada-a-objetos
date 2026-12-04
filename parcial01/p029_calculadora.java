package parcial01;
import java.util.Scanner;

public class p029_calculadora {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        System.out.println("\033[H\033[2J\033[3J");

        float numero1, numero2;
        char accion;

        System.out.println("Ingresa el primer numero: "); numero1 = obj.nextFloat();
        System.out.println("Ingresa el segundo numero: "); numero2 = obj.nextFloat();

        System.out.println("Ingresa el operasdor que quieres utilizar: ");
        System.out.println("[+] para sumar +");
        System.out.println("[-] para restar -");
        System.out.println("[*] para multiplicar *");
        System.out.println("[/] para dividir ");
        System.out.println("[^] Para la potencia"); accion = obj.next().charAt(0);

        switch (accion) {
            case '+':
                System.out.println("La suma es " + numero1 + " + "+ numero2+ " = "+ (numero1+numero2));
                break;
                
            case '-':
                System.out.println("La resta es "+ numero1 + "-"+ numero2 + "=" + (numero1-numero2));
                break;

            case '*':
                System.out.println("La multiplicacion es " + numero1 + " * "+ numero2 + " = "+ (numero1*numero2) );
                break;

            case '/':
                System.out.println("La divicion es " + numero1 + " / "+ numero2 + " = "+ (numero1/numero2) );
                break;

            case '^':
                System.out.println("La potencia es " + numero1 + " ^ "+ numero2 + " = "+ (Math.pow(numero2, numero2)) );
                break;
                
            default:
                System.out.println("Seleciona una opcion valida");
                break;
        }

        
    }
}
