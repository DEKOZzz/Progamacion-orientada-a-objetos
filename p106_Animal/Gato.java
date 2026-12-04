package p106_Animal;

public class Gato extends Animal{

    public Gato(String nombre, int edad) {
        super(nombre, edad);
    }

    public void maullar(){
        System.out.println(Nombre + " dice: miua,miua,miua");
    }

    @Override
    public String toString() {
        return "gato ["+ super.toString() + "]";
    }
}
