package p107_Persona;

public class Estudiante extends Persona{
    private String Carrera;
    private int Año;
    private double Colegiatura;

    public Estudiante(String nombre, String direccion, String carrera, int año, double colegiatura) {
        super(nombre, direccion);
        Carrera = carrera;
        Año = año;
        Colegiatura = colegiatura;
    }

    public String getCarrera() {
        return Carrera;
    }

    public int getAño() {
        return Año;
    }

    public double getColegiatura() {
        return Colegiatura;
    }

    @Override
    public String toString() {
        return "Estudiante [Nombre=" + Nombre + ", Carrera=" + Carrera + ", Direccion=" + Direccion + ", Año=" + Año
                + ", Colegiatura=" + Colegiatura + "]";
    }
}
