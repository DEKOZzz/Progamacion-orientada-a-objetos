package parcial01;

import java.util.Scanner;

public class p002_AreaCirculo {
    public static void main(String[] args) {
        double radio, area;
        Scanner lradio = new Scanner(System.in);

        System.out.println("Calculando el área de un círculo");
        System.out.print("Ingrese el radio del círculo: ");
        radio = lradio.nextDouble();

        area = Math.PI * Math.pow(radio, 2);
        System.out.printf("El círculo de radio " + radio + " tiene un área de: " + area);

        lradio.close();
    }
}
