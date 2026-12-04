package parcial01;

// p037_CalculoNotas
// Se desea calcular el promedio de 5 calificaciones introducidas por el usuario, luego evaluar el resultado

import java.util.Scanner;

public class p037_CalculoNotas {
    public static void main(String[] args) {

        float c1, c2, c3, c4, c5;
        Scanner obj = new Scanner(System.in);

        System.out.print("\033[H\033[2J\033[3J");
        System.out.println("\nCalcula el promedio y manda un mensaje\n");

        System.out.print("Calificacion 1 ? ");
        c1 = obj.nextInt();
        System.out.print("Calificacion 2 ? ");
        c2 = obj.nextInt();
        System.out.print("Calificacion 3 ? ");
        c3 = obj.nextInt();
        System.out.print("Calificacion 4 ? ");
        c4 = obj.nextInt();
        System.out.print("Calificacion 5 ? ");
        c5 = obj.nextInt();

        float prom = (c1 + c2 + c3 + c4 + c5) / 5;

        if (prom >= 0 && prom < 6)
            System.out.println("\nQuedas reprobado");
        else if (prom >= 6 && prom < 7)
            System.out.println("\nPasas de panzazo");
        else if (prom >= 7 && prom < 8)
            System.out.println("\nMuy bien, pues mejorar");
        else if (prom >= 8 && prom < 9)
            System.out.println("\nExcelente sigue así");
        else if (prom >= 9 && prom <= 10)
            System.out.println("\nPerfecto tu esfuerzo valió la pena");
        else
            System.out.println("\nPromedio fuera de rango");

        System.out.println("\nProceso terminado");
        obj.close();
    }
}