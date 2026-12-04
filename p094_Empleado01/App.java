package p094_Empleado01;

import java.util.ArrayList;
import java.util.List;

public class App {
    public static void main(String[] args) {
        List<Empleado> empleados = new ArrayList<>();

        empleados.add(new Empleado("Juan", 30, 'M', false));
        empleados.add(new Empleado("Maria", 25, 'F', true));
        empleados.add(new Empleado("Juan Luis", 35, 'M', false));
        empleados.add(new Empleado("Ana", 22, 'F', true));

        double sumaEdades = 0;

        for (int i = 0; i < empleados.size(); i++) {
            Empleado empleado = empleados.get(i);

            System.out.println("\nDatos del empleado " + (i + 1));
            System.out.println("Nombre : " + empleado.getNombre());
            System.out.println("Edad : " + empleado.getEdad());
            System.out.println("Sexo : " + empleado.getSexoTexto());
            System.out.println("Estado civil : " + empleado.getCasadoTexto());
            System.out.println(empleado.toString());

            sumaEdades += empleado.getEdad();
        }

        double promedio = sumaEdades / empleados.size();
        System.out.printf("\nEl promedio de edad es: %.2f%n", promedio);
    }
}
