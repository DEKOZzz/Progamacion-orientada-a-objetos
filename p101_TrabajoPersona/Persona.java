package p101_TrabajoPersona;

public class Persona {
    // propiedades
    private String  Nombre;
    private Trabajo Trabajp; // usamos como tipo de datos una clase ya existen, composicion


    // los contrucotres
    public Persona() {
    }
    public Persona(String nombre, Trabajo trabajp) {
        Nombre = nombre;
        Trabajp = trabajp;
    }

    // Los gets y los sets

    public String getNombre() {
        return Nombre;
    }
    public void setNombre(String nombre) {
        Nombre = nombre;
    }
    public Trabajo getTrabajp() {
        return Trabajp;
    }
    public void setTrabajp(Trabajo trabajp) {
        Trabajp = trabajp;
    }
    @Override
    public String toString() {
        return "Persona [Nombre=" + Nombre + ", Trabajp=" + Trabajp + "]";
    }
}
