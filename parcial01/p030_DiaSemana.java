package parcial01;
import java.util.Scanner;

public class p030_DiaSemana {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");
        Scanner obj = new Scanner(System.in);
        int numero;

        System.out.println("Ingresa un numeero del 1 al 7: "); numero = obj.nextInt();

        switch (numero) {
            case 1:
                System.out.println("Es lunes");
                break;
            case 2:
                System.out.println("Es martes");
                break;
            case 3:
                System.out.println("Es miercoles");
                break;
            case 4:
                System.out.println("Es jueves");
                break;
            case 5:
                System.out.println("ES viernes");
                break;
            case 6:
                System.out.println("Es sabado");
                break;
            case 7:
                System.out.println("Es domingo");
        
            default:
                System.out.println("Dia inválido, en que día vives");
                break;
        }
    System.out.println("\n\nProceso terminado ...");
        

    }
}
