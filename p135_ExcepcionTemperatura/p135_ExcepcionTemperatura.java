package p135_ExcepcionTemperatura;

import java.util.InputMismatchException;
import java.util.Scanner;

public class p135_ExcepcionTemperatura {
    
    public static double convertirAFahrenheit(double centigrados) throws TemperaturaExcesiva {
        if (centigrados > 100) {
            throw new TemperaturaExcesiva("Temperatura demasiado alta, no se puede convertir");
        }
        return (centigrados * 9 / 5) + 32;
    }

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Dame una temperatura en centigrados: ");
        
        try {
            double tempC = entrada.nextDouble();
            double tempF = convertirAFahrenheit(tempC);
            System.out.printf("%.2f grados centigrados, equivale a %.2f grados farenheit\n", tempC, tempF);
        } catch (InputMismatchException e) {
            System.out.println("La temperatura a convertir, debe ser un valor numérico");
        } catch (TemperaturaExcesiva e) {
            System.out.println("Error: p135_ExcepcionTemperatura. TemperaturaExcesiva: " + e.getMessage());
        }
    }
}
