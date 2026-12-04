package parcial01;
//p079_Angulo
//se crea una funcion para comparar el tipo de angulo
import java.util.Scanner;

public class p079_Angulo {
public static void evaluarangulo (float angulo){
    if (angulo < 0 || angulo>360){
        System.out.println("Angulo fuera de rango");
    }else if (angulo<90){
             System.out.println("Tu angulo es Agudo");
    } else if (angulo==90){ 
            System.out.println("Tu angulo es Recto");
    } else if (angulo>90 && angulo<180){ 
            System.out.println("Tu angulo es obtuso");
    } else if (angulo==180){ 
            System.out.println("Tu angulo es Llano");
    } else if (angulo>180 && angulo<360){
            System.out.println("Tu angulo es concavo");
    }else if (angulo==360){
            System.out.println("Es completo");
    }
}

public static void main (String[] args){
    float angulos;
    System.out.print("\033[H\033[2J\033[3J");
    Scanner obj = new Scanner(System.in);
    System.out.print("Ingresa el angulo que quieres comprobar?: ");
    angulos=obj.nextFloat();
    evaluarangulo(angulos);
}
}