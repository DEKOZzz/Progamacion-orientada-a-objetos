package p107_Persona;

public class App {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");

        Estudiante estudiante = new Estudiante(
                "Ana López",
                "Calle Juárez 123",
                "Ingeniería en Sistemas",
                2,
                4500.00);
        Apoyo apoyo = new Apoyo(
                "Luis Pérez",
                "Av. Hidalgo 456",
                "Licenciatura",
                8500.00);

        System.out.println("Datos del estudiante:");
        System.out.println("Nombre: " + estudiante.getNombre());
        System.out.println("Dirección: " + estudiante.getDireccion());
        System.out.println("Carrera: " + estudiante.getCarrera());
        System.out.println("Año: " + estudiante.getAño());
        System.out.printf("Colegiatura: %.2f%n", estudiante.getColegiatura());

        System.out.println("\nDatos del apoyo:");
        System.out.println("Nombre: " + apoyo.getNombre());
        System.out.println("Dirección: " + apoyo.getDireccion());
        System.out.println("Escolaridad: " + apoyo.getEscolaridad());
        System.out.printf("Paga: %.2f%n", apoyo.getPaga());
    }
}
