package parcial01;
import java.util.Scanner;

public class p041_ProcesaCalificaciones {
    public static void main(String[] args) {
        System.out.print("\033[H\033[2J\033[3J");
        float Calificacion=0, suma=0, promedio=0;
        int c,n;

        Scanner obj = new Scanner(System.in);

        System.out.println("Procesa n cantidad de calificaciones y el promedio");
        System.out.print("Cuantas calificaciones? : ");n=obj.nextInt();
        c=1;

        while (c<=n){
            System.out.printf("Califiacion  %d?: ", c++ );Calificacion=obj.nextFloat();
            suma=suma+Calificacion;            
        }

        promedio=suma/n;
        System.out.printf("La suma es: %.2f\n", suma);
        System.out.printf("El promedio es : %.2f\n",promedio);

    }
}
