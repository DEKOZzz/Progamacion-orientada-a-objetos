package p112_CuentaBancariaV2;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
        ArrayList<CuentaBancaria> cuentas = new ArrayList<>();
        CuentaDeAhorro cuentaDeAhorro = new CuentaDeAhorro(1000, 0.10);
        CuentaDeCheques cuentaDeCheques = new CuentaDeCheques(1000, 500);
        cuentas.add(cuentaDeAhorro);
        cuentas.add(cuentaDeCheques);

        System.out.println("Prueba cuenta de ahorro");
        System.out.println("Saldo: " + cuentaDeAhorro.getSaldo()
                + " / Tasa: " + cuentaDeAhorro.getTasa());
        
        boolean retira = cuentas.get(0).retira(1200);
        System.out.println("Retira 1200: " + retira + " / Saldo: "
                + cuentas.get(0).getSaldo());
        
        cuentas.get(0).deposita(500);
        System.out.println("Deposita 500: " + cuentas.get(0).getSaldo());
        
        cuentaDeAhorro.calcularInteres();
        System.out.println("Interes %10: " + cuentas.get(0).getSaldo());

        System.out.println("\nPrueba cuenta de cheques");
        System.out.println("Saldo: " + cuentaDeCheques.getSaldo()
                + " / Limite: " + cuentaDeCheques.getLimiteSobregiro()
                + " / Disponible: " + cuentaDeCheques.getDisponible());
        
        retira = cuentas.get(1).retira(1200);
        System.out.println("Retira 1200: " + retira + " / Saldo: "
                + cuentas.get(1).getSaldo());
        
        retira = cuentas.get(1).retira(400);
        System.out.println("Retira 400: " + retira + " / Saldo: "
                + cuentas.get(1).getSaldo());
        
        cuentas.get(1).deposita(500);
        System.out.println("Deposita 500: " + cuentas.get(1).getSaldo()
                + " / Disponible: " + cuentaDeCheques.getDisponible());
    }
}