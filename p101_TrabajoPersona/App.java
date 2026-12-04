package p101_TrabajoPersona;

public class App {
    public static void main(String[] args) {
    System.out.println("\033[H\033[2J\033[3J");

    Persona[] personas = {
        new Persona("Carlos Castañeda", new Trabajo(1, "Profesor", 1200)),
        new Persona("Uriel Diaz", new Trabajo(2, "Secretario", 5000)),
        new Persona("Louerdes Santoyo", new Trabajo(3, "Intendente", 10000)),
        new Persona("Maria Lopez", new Trabajo(4, "Cocinera", 2500))
    };

    double totalSalarios = 0;
    for (Persona persona : personas) {
        Trabajo trabajo = persona.getTrabajp();
        System.out.printf("%s - %s - Salario: %.0f%n",
            persona.getNombre(), trabajo.getRol(), trabajo.getSalario());
        totalSalarios += trabajo.getSalario();
    }

    System.out.println("Total de personas: " + personas.length);
    System.out.printf("Total de salarios: %.0f%n", totalSalarios);
    }
}
