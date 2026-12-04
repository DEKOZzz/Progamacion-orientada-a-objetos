package parcial01;
import java.util.ArrayList;
import java.util.Random;

public class p089_ArregloAleatorios {

    public static void Mostrar(ArrayList<Float> nums) {
        for (float n : nums) {
            System.out.printf("%.2f ", n);
        }
        System.out.println();
    }

    public static void GeneraAleatorio(ArrayList<Float> nums, int cantidad) {
        float min = 10.5f, max = 41.5f;
        Random rnd = new Random();
        for (int i = 0; i < cantidad; i++) {
            nums.add(rnd.nextFloat() * (max - min) + min);
        }
    }

    public static void SumaListas(ArrayList<Float> a1, ArrayList<Float> a2, ArrayList<Float> a3) {
        for (int i = 0; i < a1.size(); i++) {
            a3.add(a1.get(i) + a2.get(i));
        }
    }

    public static void main(String[] args) {
        int MAX = 15;
        ArrayList<Float> A = new ArrayList<>();
        ArrayList<Float> B = new ArrayList<>();
        ArrayList<Float> C = new ArrayList<>();

        // Limpieza de pantalla con \033[3J
        System.out.print("\033[H\033[2J\033[3J");
        System.out.flush();

        GeneraAleatorio(A, MAX);
        GeneraAleatorio(B, MAX);

        System.out.println("Lista A:");
        Mostrar(A);

        System.out.println("Lista B:");
        Mostrar(B);

        SumaListas(A, B, C);

        System.out.println("Suma de A y B:");
        Mostrar(C);
    }
}