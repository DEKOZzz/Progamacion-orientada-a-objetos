package parcial01;
//IMPRIME LOS NUMEROS IMPARES DECENDENTES DE N A 1 (DO..WHILE, WHILE)

import java.util.Scanner;

public class p045_ImparesDescendente {
        public static void main(String[] args) {
            Scanner obj  =new Scanner(System.in);
            int n,c,suma=0;
            char r;
            
            
            do {
                System.out.print("\033[H\033[2J\033[3J");
                System.out.println("Imprime numeros pares de 2 a n ");
                System.out.println("Hasta que numero quieres que termine?: ");n=obj.nextInt();
                if (n%2==0)n--;
                c=n;
                while (c >=1){  //Se ejecuta iniciando en c y termina en n
                    System.out.printf("%d ",c);
                    suma +=c;
                    c-=2;

                }
                System.out.printf("\n\nLa suma es = %,d",suma);
                System.out.println("Deseas continuar (S/N)?: ");
                r=Character.toUpperCase(obj.next().charAt(0));

            }while (r!= 'N');   //REPITE HASTA QUE LA RESPUESTA SEA N
            System.out.println("Proceso terminado...");
        }
}
