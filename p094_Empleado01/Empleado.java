package p094_Empleado01;

public class Empleado {

    // Aqui van los valores de la clase; son variables privadas
    private String nombre;
    private int edad;
    private char sexo;
    private boolean casado;

    // Constructor vacío
    public Empleado() {
        this.nombre = "";
        this.edad = 0;
        this.sexo = 'H';
        this.casado = false;
    }

    // Aqui va el constructor de la clase, que rellena los valores de las propiedades
    public Empleado(String nombre, int edad, char sexo, boolean casado) {
        this.nombre = nombre;
        this.edad = edad;
        this.sexo = sexo;
        this.casado = casado;
    }

    // Para cada propiedad tengo un método get para sacar el valor
    // y un método set para establecer un valor
    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public int getEdad() {
        return edad;
    }

    public void setEdad(int edad) {
        this.edad = edad;
    }

    public char getSexo() {
        return sexo;
    }

    public void setSexo(char sexo) {
        this.sexo = sexo;
    }

    public String getSexoTexto() {
        if (sexo == 'h' || sexo == 'H' || sexo == 'm' || sexo == 'M') {
            return "Hombre";
        }
        return "Mujer";
    }

    public boolean isCasado() {
        return casado;
    }

    public boolean getCasado() {
        return casado;
    }

    public String getCasadoTexto() {
        if (sexo == 'h' || sexo == 'H' || sexo == 'm' || sexo == 'M') {
            return casado ? "Casado" : "Soltero";
        }
        return casado ? "Casada" : "Soltera";
    }

    public void setCasado(boolean casado) {
        this.casado = casado;
    }

    @Override
    public String toString() {
        return "Empleado [Nombre=" + nombre + ", Edad=" + edad + ", Sexo=" + getSexoTexto() + ", Estado civil=" + getCasadoTexto() + "]";
    }
}
