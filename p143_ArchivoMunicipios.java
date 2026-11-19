import java.io.*;

public class p143_ArchivoMunicipios {
    public static void main(String[] args) {
        String nombreArchivo = "deportes.txt";
        String[] deportes = {
            "Fútbol",
            "Béisbol",
            "Ciclismo",
            "Atletimso",
            "Natación",
            "Motociclismo"
        };

        // Escribir datos en el archivo
        System.out.println("Escribiendo datos en el archivo...");
        try (BufferedWriter bw = new BufferedWriter(new FileWriter(nombreArchivo))) {
            for (String deporte : deportes) {
                bw.write(deporte);
                bw.newLine();
            }
            System.out.println("Datos escritos correctamente.");
        } catch (IOException e) {
            System.out.println("Error al escribir en el archivo: " + e.getMessage());
            return;
        }

        // Leer datos del archivo y mostrarlos
        System.out.println("Leyendo datos del archivo:");
        try (BufferedReader br = new BufferedReader(new FileReader(nombreArchivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                System.out.println(linea);
            }
        } catch (IOException e) {
            System.out.println("Error al leer el archivo: " + e.getMessage());
        }
    }
}