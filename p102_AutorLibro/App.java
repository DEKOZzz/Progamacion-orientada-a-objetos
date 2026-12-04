package p102_AutorLibro;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
    System.out.println("\033[H\033[2J\033[3J");

    ArrayList<Libro> libros = new ArrayList<>();
    libros.add(new Libro("978-84-376-0494-7", "Don Quijote de la Mancha",
        new Autor("Miguel de Cervantes", "miguel.cervantes@example.com"), 15.50, 3));
    libros.add(new Libro("978-84-376-0495-4", "Cien años de soledad",
        new Autor("Gabriel Garcia Marquez", "gabriel.marquez@example.com"), 18.75, 4));
    libros.add(new Libro("978-84-376-0496-1", "Rayuela",
        new Autor("Julio Cortazar", "julio.cortazar@example.com"), 20.00, 2));
    libros.add(new Libro("978-84-376-0497-8", "Ficciones",
        new Autor("Jorge Luis Borges", "jorge.borges@example.com"), 14.25, 5));
    libros.add(new Libro("978-84-376-0498-5", "Pedro Paramo",
        new Autor("Juan Rulfo", "juan.rulfo@example.com"), 12.50, 3));
    libros.add(new Libro("978-84-376-0499-2", "La sombra del viento",
        new Autor("Carlos Ruiz Zafon", "carlos.zafon@example.com"), 22.00, 2));

    double totalDinero = 0;
    int totalEjemplares = 0;

    System.out.println("Libros registrados:");
    for (Libro libro : libros) {
        System.out.println(libro);
        System.out.printf("Total del libro: %.2f%n%n", libro.getTotal());
        totalDinero += libro.getTotal();
        totalEjemplares += libro.getCant();
    }

    System.out.println("Total de libros: " + libros.size());
    System.out.println("Total de ejemplares: " + totalEjemplares);
    System.out.printf("Total del dinero: %.2f%n", totalDinero);
    }
}
