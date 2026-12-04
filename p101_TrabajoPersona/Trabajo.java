package p101_TrabajoPersona;

public class Trabajo {
    // propieddades son privadas para derle encapsulamiento
    private int Id;
    private  String Rol;
    private double Salario;
    
    //constructores
    public Trabajo() { // constructor vacio, permite crear un objeto sin valores para sus propiedades
    }

    public Trabajo(int id, String rol, double salario) { // constructor con parametros
        Id = id;
        Rol = rol;
        Salario = salario;
    }
    
    // los gets y los sets, para cada una de sus propiedades

    public int getId() {
        return Id;
    }

    public void setId(int id) {
        Id = id;
    }

    public String getRol() {
        return Rol;
    }

    public void setRol(String rol) {
        Rol = rol;
    }

    public double getSalario() {
        return Salario;
    }

    public void setSalario(double salario) {
        Salario = salario;
    }

    @Override
    public String toString() {
        return "Trabajo [Id=" + Id + ", Rol=" + Rol + ", Salario=" + Salario + "]";
    }

    
    
    

}
