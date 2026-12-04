package parcial01;
import java.util.Scanner;

public class p050_ConversionTemperaturas {
    public static void main(String[] args) {
        Scanner obj = new Scanner(System.in);
        float ini, fin, convertir;
        String salir;
        do{
            System.out.print("\033[H\033[2J\033[3J");
            System.out.print("Ingresa tu temperatura inicial en grados centigrados: ");ini=obj.nextFloat();
            System.out.print("Ingresa tu temperatura final en grados centigrados: ");fin=obj.nextFloat();
            obj.nextLine();
            for(float i =ini;i<=fin;i++){
                convertir = (i*9/5)+32;
                System.out.printf("%5.2f - %,3.2f\n",i, convertir);
            }
            System.out.print("Desea continuar (S/N)? "); salir = obj.nextLine(); 
       }while (!salir.equalsIgnoreCase("n"));
        System.out.println("Proceso terminado...");
        obj.close();

    }
}
