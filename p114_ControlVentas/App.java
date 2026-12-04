package p114_ControlVentas;

public class App {
    public static void main(String[] args) {
        limpiarPantalla();

        Tienda tienda = new Tienda("Control de ventas", "Carlos Castaneda", "Av. Luis Moya 345");

        Cliente felipe = new Cliente("Felipe Calderon", "Las Lomas 123", "calde@msn.com");
        Cliente enrique = new Cliente("Enrique Peña", "5 de Mayo 321", "quique@gmail.com");
        Cliente andres = new Cliente("Andres Lopez", "Palacio Nacional 321", "peje@yahoo.com");
        Cliente xochitl = new Cliente("Xochitl Gelatinas", "Danone 123", "xochitl@presidencia.gob.mx");

        tienda.agregarCliente(felipe);
        tienda.agregarCliente(enrique);
        tienda.agregarCliente(andres);
        tienda.agregarCliente(xochitl);

        System.out.println("Reporte de clientes sin ventas:");
        tienda.reporte();

        felipe.agregarVenta(new VentaContado("Martillo", 10.0, 60.50, 10.0, "Sacabocados"));
        felipe.agregarVenta(new VentaCredito("Pala", 2.0, 1170.55, 3.0, 10.0));

        enrique.agregarVenta(new VentaCredito("Clavo", 2.5, 520.34, 2.0, 10.0));
        enrique.agregarVenta(new VentaCredito("Cinta de aislar", 5.0, 71.34, 6.0, 20.0));
        enrique.agregarVenta(new VentaContado("Pinzas", 10.0, 650.33, 20.0, "Taladro"));

        andres.agregarVenta(new VentaContado("Thiner", 50.0, 65.00, 10.0, "Aerosol"));

        System.out.println();
        System.out.println("Reporte de ventas de los clientes:");
        tienda.reporte();
    }

    private static void limpiarPantalla() {
        System.out.println("\033[H\033[2J\033[3J");
    }
}
