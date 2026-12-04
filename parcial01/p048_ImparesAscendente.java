package parcial01;
import java.util.Scanner;

public class p048_ImparesAscendente {
    public static void main(String[] args) {
        System.out.print("\033[H\033[2J\033[3J");
        int numero, i, suma=0;
        float promedio=0;
        String salir;

        Scanner obj = new Scanner(System.in);
        do{
            System.out.print("Introduce el numero n: ");numero=obj.nextInt();
            obj.nextLine();
            for (i=0; i<=numero;i++){
                if(i % 2 != 0){System.out.println(i); suma = suma + i; promedio++; }
            }
            System.out.println("La suma de todos los numeros impares es "+ suma);
            System.out.println("El promedio de la suma es :  "+ suma/promedio);
            System.out.print("Desea continuar (S/N)? ");salir = obj.nextLine(); 
       }while (!salir.equalsIgnoreCase("S"));
        System.out.println("Proceso terminado...");
        obj.close();
    }
}