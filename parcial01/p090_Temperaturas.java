package parcial01;
// p081_InicializaArregloNumeros
// Inicializa dinámicamente una lista de números y la imprime
import java.util.ArrayList;

public class p090_Temperaturas {
    public static void main(String[] args) {
        ArrayList<Float> temperaturas = new ArrayList<>();

        temperaturas.add(2.34f);
        temperaturas.add(44.56f);
        temperaturas.add(7.89f);
        temperaturas.add(0.5f);
        temperaturas.add(2.5f);
        temperaturas.add(4.67f);
        temperaturas.add(40.3f);
        temperaturas.add(22.35f);
        temperaturas.add(56.22f);

        System.out.print("\033[H\033[2J\033[3J");

        System.out.printf("Primer elemento de la lista %.2f\n", temperaturas.get(0));
        System.out.printf("Tercer elemento de la lista %.2f\n", temperaturas.get(2));

        System.out.println("Elementos del arreglo: ");
        for(float t: temperaturas){
            System.out.printf("%.2f ", t);
        }
        System.out.println();

        System.out.println("\nElementos del arreglo mayores a 10 = 0: ");
        for (int i = 0; i < temperaturas.size(); i++) {
            if (temperaturas.get(i) > 10.0f){
                temperaturas.set(i, 0.0f);            }
        }

        System.out.println("Elementos modificados: ");
        for (float t : temperaturas){
            System.out.printf("%.2f ", t);
        }
        System.out.println();
    }
}
