package p132_ExcepcionRaiz;

import java.util.Scanner;

public class p132_ExcepcionRaiz {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        System.out.print("Introduce un número: ");
        
        try {
            double numero = Double.parseDouble(entrada.nextLine());
            if (numero < 0) {
                throw new Exception("Número negativo");
            }
            double resultado = Math.sqrt(numero);
            System.out.printf("El resultado es: %.2f\n", resultado);
        } catch (Exception e) {
            System.out.println("Error no puedo calcular la raíz cuadrada");
        }
    }
}
