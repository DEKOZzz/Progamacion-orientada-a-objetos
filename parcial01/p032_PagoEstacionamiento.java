package parcial01;
import java.util.Scanner;

public class p032_PagoEstacionamiento {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");
        int op;
        float tasa=0, pago=0, impuesto=0,total=0;
        String Salida="";
        Scanner obj = new Scanner(System.in);
        System.out.println("System.out.println(\"Administra el pago por estacionamiento de acuerdo a la Zona");
        System.out.println(" 1- Estacionamiento Tabuca 3%");
        System.out.println(" 2- Estacionamiento Portales 5%");
        System.out.println(" 3- Estacionamiento Conquistadore 10%");
        System.out.println(" 4- Estacionamiento Pajaros Caidos 15%");
        System.out.print("Elige una opcion? "); op = obj.nextInt();
        System.out.print("Pago efectuado? "); pago = obj.nextFloat();

        switch (op) {
            case 1:
                tasa = 0.03f;
                break;
            case 2:
                tasa = 0.05f;
                break;
            case 3:
                tasa = 0.10f;
                break;
            case 4:
                tasa = 0.15f;
                break;
            default:
                System.out.println("Opcion invalida !!!");
                break;
        }

        impuesto = pago * tasa;
        total = pago + impuesto;

        Salida = String.format("\n Elegiste el estacionamiento %d \n Pagaste %.2f Por el tiempo de uso\n Corresponde un impuesto de %,.2f \n El total es de %,.2f", op,pago,impuesto,total);

        System.out.println(Salida);

        System.out.println("Proceso terminado ...");

    }
}

