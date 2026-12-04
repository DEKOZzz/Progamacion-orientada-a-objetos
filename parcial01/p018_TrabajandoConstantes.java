package parcial01;

// trabajar con constantes
public class p018_TrabajandoConstantes {
    static final double DESCUENTO =  0.10;
    static final int VELOCIDADLUZ =  30000;
    static final float TASA = 0.5f;
    static final byte SEPARADOR =  113;

    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");

        System.out.println("La cosntantes son : ");
        System.out.printf("descuento x 2 : %.2f\n", 2 * DESCUENTO);
        System.out.printf("velocidad / 2 : %d\n", VELOCIDADLUZ / 2);
        System.out.printf("tasa          : %.2f\n", TASA);
        System.out.printf("separador     : %d\n", SEPARADOR);

    }
}