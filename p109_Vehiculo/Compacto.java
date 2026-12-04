package p109_Vehiculo;

public class Compacto extends Vehiculo{
    private int Pasajeros;
    private int Puertas;

    public Compacto(String serie, String marca, int año, double precio, int pasajeros, int puertas) {
        super(serie, marca, año, precio);
        Pasajeros = pasajeros;
        Puertas = puertas;
    }

    public int getPasajeros() {
        return Pasajeros;
    }

    public int getPuertas() {
        return Puertas;
    }

    @Override
    public String toString() {
        return "Compacto [Serie=" + Serie + ", Pasajeros=" + Pasajeros + ", Marca=" + Marca + ", Puertas=" + Puertas
                + ", Año=" + Año + ", Precio=" + Precio + "]";
    }

        
}
