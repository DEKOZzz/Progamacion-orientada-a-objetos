import java.io.*;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;

class Estudiante implements Serializable {
    private static final long serialVersionUID = 1L;
    private String nombre;
    private int edad;
    private double promedio;
    private char sexo; // 'H' / 'M'

    public Estudiante(String nombre, int edad, double promedio, char sexo) {
        this.nombre = nombre;
        this.edad = edad;
        this.promedio = promedio;
        this.sexo = Character.toUpperCase(sexo);
    }

    public String getNombre() {
        return nombre;
    }

    public int getEdad() {
        return edad;
    }

    public double getPromedio() {
        return promedio;
    }

    public char getSexo() {
        return sexo;
    }

    @Override
    public String toString() {
        return String.format("Nombre: %s | Edad: %d | Promedio: %.2f | Sexo: %c",
                nombre, edad, promedio, sexo);
    }
}

class Procesa {
    private static final String ARCHIVO = "estudiantes.dat";
    private List<Estudiante> estudiantes = new ArrayList<>();
    private Scanner sc;

    public Procesa(Scanner sc) {
        this.sc = sc;
    }

    public void capturaDatos() {
        try {
            System.out.print("Nombre: ");
            String nombre = sc.nextLine().trim();

            System.out.print("Edad: ");
            int edad = Integer.parseInt(sc.nextLine().trim());

            System.out.print("Promedio: ");
            double promedio = Double.parseDouble(sc.nextLine().trim());

            System.out.print("Sexo (H/M): ");
            String sexoStr = sc.nextLine().trim();
            if (sexoStr.isEmpty()) {
                System.out.println("Sexo inválido.");
                return;
            }
            char sexo = Character.toUpperCase(sexoStr.charAt(0));

            estudiantes.add(new Estudiante(nombre, edad, promedio, sexo));
            System.out.println("Estudiante agregado al arreglo.");
        } catch (NumberFormatException e) {
            System.out.println("Error: ingrese un número válido para edad o promedio.");
        }
    }

    public void grabarDatos() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(ARCHIVO))) {
            oos.writeObject(estudiantes);
            System.out.println("Datos grabados correctamente en " + ARCHIVO);
        } catch (IOException e) {
            System.out.println("Error al grabar los datos: " + e.getMessage());
        }
    }

    @SuppressWarnings("unchecked")
    public void leerDatos() {
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(ARCHIVO))) {
            Object obj = ois.readObject();
            if (obj instanceof List<?>) {
                estudiantes = (List<Estudiante>) obj;
                System.out.println("Datos cargados correctamente desde " + ARCHIVO);
            }
        } catch (FileNotFoundException e) {
            System.out.println("El archivo aún no existe. Grabe datos primero.");
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error al leer los datos: " + e.getMessage());
        }
    }

    public void mostrarDatos() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay datos de estudiantes para mostrar.");
            return;
        }
        System.out.println("\n--- LISTA DE ESTUDIANTES ---");
        for (int i = 0; i < estudiantes.size(); i++) {
            System.out.println((i + 1) + ". " + estudiantes.get(i));
        }
    }

    public void calcularEstadisticas() {
        if (estudiantes.isEmpty()) {
            System.out.println("No hay estudiantes registrados para calcular estadísticas.");
            return;
        }

        double sumaPromedios = 0;
        int sumaEdades = 0;
        int hombres = 0;
        int mujeres = 0;

        for (Estudiante est : estudiantes) {
            sumaPromedios += est.getPromedio();
            sumaEdades += est.getEdad();
            if (est.getSexo() == 'H') {
                hombres++;
            } else if (est.getSexo() == 'M') {
                mujeres++;
            }
        }

        double promedioCalificaciones = sumaPromedios / estudiantes.size();
        double promedioEdades = (double) sumaEdades / estudiantes.size();

        System.out.println("\nESTADÍSTICAS");
        System.out.printf("Promedio de calificaciones: %.2f%n", promedioCalificaciones);
        System.out.printf("Promedio de edades: %.1f años%n", promedioEdades);
        System.out.println("Cantidad de hombres: " + hombres);
        System.out.println("Cantidad de mujeres: " + mujeres);
    }
}

public class p145_ArchivoEstudiante {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Procesa procesa = new Procesa(sc);
        int opcion = 0;

        do {
            System.out.println("\nMENÚ");
            System.out.println("1. Capturar datos");
            System.out.println("2. Grabar datos");
            System.out.println("3. Leer datos");
            System.out.println("4. Mostrar datos");
            System.out.println("5. Calcular estadísticas");
            System.out.println("6. Salir");
            System.out.print("Elige una opción: ");

            try {
                opcion = Integer.parseInt(sc.nextLine().trim());
                switch (opcion) {
                    case 1:
                        procesa.capturaDatos();
                        break;
                    case 2:
                        procesa.grabarDatos();
                        break;
                    case 3:
                        procesa.leerDatos();
                        break;
                    case 4:
                        procesa.mostrarDatos();
                        break;
                    case 5:
                        procesa.calcularEstadisticas();
                        break;
                    case 6:
                        System.out.println("Saliendo del programa...");
                        break;
                    default:
                        System.out.println("Opción no válida. Intente de nuevo.");
                }
            } catch (NumberFormatException e) {
                System.out.println("Por favor ingrese un número válido.");
            }
        } while (opcion != 6);

        sc.close();
    }
}
