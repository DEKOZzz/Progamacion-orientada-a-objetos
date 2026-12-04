package p103_ClienteFactura;

import java.util.ArrayList;

public class App {
    public static void main(String[] args) {
    System.out.println("\033[H\033[2J\033[3J");

    ArrayList<Factura> facturas = new ArrayList<>();
    facturas.add(new Factura("F-001", "2026-09-29",
        new Cliente(1, "Ana Perez", "ana.perez@example.com", "555-0101"), 1250.00));
    facturas.add(new Factura("F-002", "2026-09-29",
        new Cliente(2, "Luis Gomez", "luis.gomez@example.com", "555-0102"), 2375.50));
    facturas.add(new Factura("F-003", "2026-09-29",
        new Cliente(3, "Maria Torres", "maria.torres@example.com", "555-0103"), 890.75));

    double totalFacturado = 0;
    System.out.println("Facturas registradas:");
    for (Factura factura : facturas) {
        System.out.println(factura);
        totalFacturado += factura.getTotal();
    }

    System.out.println("Total de facturas: " + facturas.size());
    System.out.printf("Total facturado: %.2f%n", totalFacturado);
    }
}
