package p123_Organismo;

public class App {
    public static void main(String[] args) {
        Perro miPerro = new Perro("Lassie");
        System.out.println("Mi perro " + miPerro.getNombre() + ", en accion:");
        miPerro.respiracion();
        miPerro.movimiento();
        miPerro.crecimiento();
        miPerro.multiCelular();
        miPerro.sangreCaliente();
        miPerro.correr();
        miPerro.cuatroPatas();

        System.out.println();

        Perico miPerico = new Perico("Sparrow");
        System.out.println("Mi perico " + miPerico.getNombre() + ", en accion:");
        miPerico.respiracion();
        miPerico.movimiento();
        miPerico.crecimiento();
        miPerico.multiCelular();
        miPerico.sangreCaliente();
        miPerico.volar();
        miPerico.dosPatas();
    }
}
