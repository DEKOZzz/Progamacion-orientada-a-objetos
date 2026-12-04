package parcial01;
// funcion que regresa el menor de 4 numeoros

import java.util.Scanner;

public class p075_NumeroMenor {
    //calcula el menor de 4 numeros enteros
    public int menor (int n1, int n2, int n3, int n4) {
        int menor=0;
        if(n1<n2 && n1<n3 && n1<n4)
             menor=n1;
        else if(n2<n1 && n2<n3 && n2<n4)
             menor=n2;
        else if(n3<n1 && n3<n2 && n3<n4)
             menor=n3;
        else if(n4<n1 && n4<n2 && n4<n3)
             menor=n4;

        return menor;
    }

    void main (){
        int menor, n1,n2,n3,n4;
        System.out.print("\033[H\033[2J\033[3J");
        Scanner obj = new Scanner(System.in);
        System.out.println("Ingresa los numeros que quieres calcular:");
        System.out.print("Ingresa numero 1: ");n1= obj.nextInt();
        System.out.print("Ingresa numero 2: ");n2= obj.nextInt();
        System.out.print("Ingresa numero 3: ");n3= obj.nextInt();
        System.out.print("Ingresa numero 4: ");n4= obj.nextInt();
        menor = menor(n1, n2, n3, n4);
        System.out.printf("El menor es: %d", menor);
        obj.close();
    }
}
