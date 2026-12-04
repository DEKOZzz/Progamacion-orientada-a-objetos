package p106_Animal;

public class Animal {

    protected String Nombre; //permite que la clase hija adceda a esta propiedad
    private int Edad;


    public Animal(String nombre, int edad) {
        Nombre = nombre;
        Edad = edad;
    }

    public String getNombre() {
        return Nombre;
    }

    public int getEdad() {
        return Edad;
    }

    public void comer (){
        System.out.println(Nombre + " esta comiendo lo que encuentra");
    }
    
    public void dormir (){
        System.out.println(Nombre + " esta durmiedo donde puede");
    }

    @Override
    public String toString() {
        return "Animal [Nombre=" + Nombre + ", Edad=" + Edad + "]";
    }

    
}