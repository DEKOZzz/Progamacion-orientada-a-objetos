package parcial01;
// p038_AceptarEstudianteV2
// Dado el nombre del estudiante, sexo (h/m), su edad y tres calificaciones, decidir si el estudiante es aceptado.
// La Universidad Kitty Kat SA es solo para mujeres mayores de 21 años con un promedio de entre 8 y 9.5.

import java.util.Scanner;

public class p038_AceptarEstudianteV2 {
    public static void main(String[] args) {
        String nombre;
        char sexo;
        int edad;
        float c1, c2, c3, prom;
        Scanner obj = new Scanner(System.in);

        System.out.print("\033[H\033[2J\033[3J");
        System.out.println("Universidad Kitty Kat SA\nSistema de Admisión\n");

        System.out.print("Nombre ? "); nombre = obj.nextLine();
        System.out.print("Sexo (h/m) ? "); sexo = Character.toLowerCase(obj.next().charAt(0));
        System.out.print("Edad ? "); edad = obj.nextInt();
        System.out.print("Dame 3 calificaciones separadas por espacio ? ");
        c1 = obj.nextFloat();
        c2 = obj.nextFloat();
        c3 = obj.nextFloat();

        prom = (c1 + c2 + c3) / 3;

        if (sexo == 'm' && edad > 21 && (prom >= 8 && prom <= 9.5)) {
            System.out.printf("\nResultado: Estudiante %s aceptada.\n", nombre);
        } else {
            System.out.printf("\nResultado: Estudiante %s no fue aceptada (no cumple con las condiciones).\n", nombre);
        }

        System.out.println("\nProceso terminado");
        obj.close();
    }
}