package parcial01;
import java.util.Scanner;

public class p049_ParesDescendente {
    public static void main(String[] args) {
        System.out.print("\033[H\033[2J\033[3J");
        int numero, i, suma=0;
        float promedio=0;
        String salir;

        Scanner obj = new Scanner(System.in);
        do{
            System.out.print("Introduce un numero menor a 100: ");numero=obj.nextInt();
            obj.nextLine();
            System.out.println("Numeros pares entre 100 y "+numero+" :");
            for (i=100; i>=numero;i--){
                if(i % 2 == 0){System.out.println(i); suma = suma + i; promedio++; }
            }
            System.out.println("La suma de todos los numeros impares es "+ suma);
            System.out.println("El promedio de la suma es :  "+ suma/promedio);
            System.out.print("Desea continuar (S/N)? ");salir = obj.nextLine(); 
       }while (!salir.equalsIgnoreCase("S"));
        System.out.println("Proceso terminado...");
        obj.close();
    }
}
