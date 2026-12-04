package parcial01;
import java.util.Scanner;

public class p027_AceptarEstudiante {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");
        String nombre;
        int edad;
        float calificacion1, calificacion2;

        Scanner obj = new Scanner(System.in);
        System.out.println("Acepta a un estudiante en base a su edad y sus calificaciones\n");

        System.out.print("Dame tu nombre ? "); nombre = obj.nextLine();
        System.out.print("Dame tu edad: "); edad = obj.nextInt();
        System.out.print("Ingresa Calificacion 1: "); calificacion1= obj.nextFloat();
        System.out.print("Ingresa Calificacion 2: "); calificacion2= obj.nextFloat();

        if (edad>=18){
                System.out.println("Eres mayor de edad, continuamos ");
                if (calificacion1>=8 && calificacion2>=8){
                    System.out.printf("\nBIENVENIDO %s tienes %d y calificaciones %.2f,%.2f ... ACEPTADO\n",nombre,edad,calificacion1,calificacion2);
                }
                else
                    System.out.println("Solo aceptamos alumnos con promedio de 8 en adelante");
        }
            
        else System.out.println("No puedes Ingresar por ser menor de edad, solo aceptamos mayores de edad");

        System.out.println("\nProceso terminado ...");
    }

}
