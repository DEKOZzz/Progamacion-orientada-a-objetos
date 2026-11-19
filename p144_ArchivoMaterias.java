import java.io.*;
import java.util.Scanner;

public class p144_ArchivoMaterias {
    public static void main(String[] args) {
        String nombreArchivo = "materias.txt";
        Scanner sc = new Scanner(System.in);

        System.out.print("Introduce materias cursadas (separadas por coma): ");
        String entrada = sc.nextLine();
        String[] materias = entrada.split(",");

        // Escribir materias en el archivo
        System.out.println("Escribiendo materias en el archivo...");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
            for (String materia : materias) {
                String limpia = materia.trim();
                if (!limpia.isEmpty()) {
                    bw.write(limpia);
                    bw.newLine();
                }
            }
            System.out.println("Datos guardados con éxito.");
        } catch (IOException e) {
            System.out.println("Error al guardar las materias: " + e.getMessage());
            sc.close();
            return;
        }

        // Leer materias desde el archivo y mostrarlas
        System.out.println("Leyendo materias desde el archivo:");
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer las materias: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}