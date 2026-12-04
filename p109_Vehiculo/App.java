package p109_Vehiculo;

public class App {
    public static void main(String[] args) {
        System.out.println("=== Registro de vehículos ===");

        Compacto compacto1 = new Compacto("CP0100010122", "Ford", 2023, 125345.22, 4, 2);
        Compacto compacto2 = new Compacto("CP010001415555", "Nissan", 2010, 54500.33, 6, 4);
        Camioneta camioneta1 = new Camioneta("CA104014544", "Dina", 2008, 234567.15, 450.0, 4);
        Camioneta camioneta2 = new Camioneta("CA774814599", "Hongyan", 2023, 934577.98, 1200.0, 6);

    
        System.out.println("\nCompacto 1: " + compacto1);
        System.out.println("Compacto 2: " + compacto2);
        System.out.println("Camioneta 1: " + camioneta1);
        System.out.println("Camioneta 2: " + camioneta2);
        

        System.out.println("\nCalculando el total de precio de todos los vehículos...");
        System.out.println("\nCompacto 1 PRECIO :" + compacto1.getPrecio());
        System.out.println("Compacto 2 PRECIO :" +compacto2.getPrecio());
        System.out.println("Camionet 1 PRECIO :" +camioneta1.getPrecio());
        System.out.println("Compacto 2 PRECIO : " +camioneta2.getPrecio());
        double total = compacto1.getPrecio() + compacto2.getPrecio() + camioneta1.getPrecio() + camioneta2.getPrecio();

        System.out.println("\nLa suma de precios es: " + total);
    }
}
