package p123_Organismo;

public class Organismo {
    private final String nombre;

    public Organismo(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }

    public void respiracion() {
        System.out.println("Respirando...");
    }

    public void movimiento() {
        System.out.println("Moviendose...");
    }

    public void crecimiento() {
        System.out.println("Creciendo...");
    }
}
