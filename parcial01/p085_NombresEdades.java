package parcial01;
// p085_NombresEdades
// Lee n nombres y edades en listas dinámicas, los muestra y calcula el promedio de edad
import java.util.ArrayList;
import java.util.Scanner;

public class p085_NombresEdades {

    public static void main(String[] args) {
        int n, edad, suma = 0;
        float promedio;
        String nombre;
        Scanner obj = new Scanner(System.in);
        ArrayList<String> nombres = new ArrayList<>();
        ArrayList<Integer> edades = new ArrayList<>();

        System.out.print("\033[H\033[2J\033[3J");

        System.out.print("¿Cuántos nombres con edad deseas procesar? ");
        n = obj.nextInt();
        obj.nextLine(); // Limpiar el buffer del scanner

        System.out.printf("Introduce los %d nombres y edades:\n", n);
        for (int i = 0; i < n; i++) {
            System.out.printf("Nombre %d: ", i + 1);
            nombre = obj.nextLine();
            System.out.printf("Edad %d: ", i + 1);
            edad = obj.nextInt();
            obj.nextLine(); // Limpiar el buffer

            nombres.add(nombre);
            edades.add(edad);
        }

        System.out.println("\nLa lista de nombres y edades capturadas es:");
        for (int i = 0; i < nombres.size(); i++) {
            System.out.printf("Nombre: %-15s Edad: %d\n", nombres.get(i), edades.get(i));
            suma += edades.get(i);
        }

        promedio = (float) suma / edades.size();
        System.out.printf("\nLa suma de las edades es %d", suma);
        System.out.printf("\nEl promedio de edad es %.2f\n", promedio);
    }
}