package parcial01;

public class p001_holamundo {
    public static void main(String[] args) {
        String amigo = "Carlos";
        String hermano = "Mateo";
        String mensaje = String.format("Tanto %s como %s desean aprender java", amigo, hermano);
        System.out.println(mensaje);
        System.out.println("\nHola amigo " + amigo + ", bienvenido a Java");
        System.out.println("\nMi amigo es " + amigo + " y mi hermano es " + hermano);
        System.out.println("\n" + mensaje);
    }
}