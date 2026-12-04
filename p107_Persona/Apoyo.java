package p107_Persona;

public class Apoyo extends Persona{
    private String Escolaridad;
    private double Paga;

    public Apoyo(String nombre, String direccion, String escolaridad, double paga) {
        super(nombre, direccion);
        Escolaridad = escolaridad;
        Paga = paga;
    }

    public String getEscolaridad() {
        return Escolaridad;
    }

    public double getPaga() {
        return Paga;
    }

    @Override
    public String toString() {
        return "Apoyo [Nombre=" + Nombre + ", Escolaridad=" + Escolaridad + ", Direccion=" + Direccion + ", Paga="
                + Paga + "]";
    }

    
    
}
