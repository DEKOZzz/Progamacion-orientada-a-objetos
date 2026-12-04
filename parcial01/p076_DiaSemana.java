package parcial01;
// p076_DiaSemana
// funcion que regresa el dia de la semana 1-7 con letra se asume 1 lunes


// funcion que regresa el dia de la semana como palabra 

import java.util.Scanner;

public class p076_DiaSemana {
public static String DiaSemana(int dia){
    String dialetra="";
    switch (dia) {
        case 1: dialetra="Lunes";break;
        case 2: dialetra="Martes";break;
        case 3: dialetra="Miercoles";break;
        case 4: dialetra="Jueves";break;
        case 5: dialetra="Viernes";break;
        case 6: dialetra="Sabado";break;
        case 7: dialetra="Domingo";break;    
        default:dialetra="Ingresa valores validos, N/A";break;
    }
    return dialetra;
}


public static void main(String[] args){
    System.out.print("\033[H\033[2J\033[3J");
    String dialetra="";
    int dia;
    Scanner obj = new Scanner(System.in);
    System.out.print("Dame un dia entre 1  y 7 como numero: ");dia = obj.nextInt();
    dialetra = DiaSemana(dia);
    System.out.println("El dia de la semana con letra es "+ dialetra);

}
}