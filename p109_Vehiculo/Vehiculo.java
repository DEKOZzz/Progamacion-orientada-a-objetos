package p109_Vehiculo;

public class Vehiculo {
    protected String Serie;
    protected String Marca;
    protected int Año;
    protected double Precio;


    public Vehiculo(String serie, String marca, int año, double precio) {
        Serie = serie;
        Marca = marca;
        Año = año;
        Precio = precio;
    }


    public String getSerie() {
        return Serie;
    }


    public String getMarca() {
        return Marca;
    }


    public int getAño() {
        return Año;
    }


    public double getPrecio() {
        return Precio;
    }


    @Override
    public String toString() {
        return "Vehiculo [Serie=" + Serie + ", Marca=" + Marca + ", Año=" + Año + ", Precio=" + Precio + "]";
    }
    
}
