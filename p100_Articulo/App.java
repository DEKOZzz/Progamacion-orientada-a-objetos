package p100_Articulo;

public class App {
    public static void main(String[] args) {
    System.out.print("\033[H\033[2J\033[3J");

        Articulo articulo1 = new Articulo("A101", "Pluma Roja", 888, 0.08);
        Articulo articulo2 = new Articulo("A101", "Pluma Roja", 999, 0.99);

        System.out.println(articulo1);
        System.out.println(articulo2);

        System.out.println("Id es: " + articulo2.getId());
        System.out.println("Desc es: " + articulo2.getDescripcion());
        System.out.println("Cant es: " + articulo2.getCantidad());
        System.out.println("PrecioUnit es: " + String.format("%.2f", articulo2.getPrecioUnitario()));
        System.out.println("El Total es: " + String.format("%.2f", articulo2.calcularTotal()));

        System.out.println();
        System.out.println("Todos los articulos");

        Articulo[] articulos = {
                new Articulo("A101", "Pluma Roja", 999, 0.99),
                new Articulo("A102", "Pluma Azul", 934, 1.2),
                new Articulo("P103", "Lapiz del 12", 456, 0.5)
        };

        double totalVenta = 0;
        for (Articulo articulo : articulos) {
            System.out.println(articulo);
            totalVenta += articulo.calcularTotal();
        }

        System.out.println("Total venta: " + (int) Math.floor(totalVenta));
    }
}
