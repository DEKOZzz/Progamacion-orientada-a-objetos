package p118_Juego;

public class App {
    public static void main(String[] args) {
        System.out.println("\033[H\033[2J\033[3J");
        System.out.println("\nJuego dados");
        JuegoDados juego1 = new JuegoDados();
        juego1.iniciar();
        juego1.jugar();
        juego1.finalizar();
        
        System.out.println("\nJuego adivina numero...");
        JuegoAdivina juego2 = new JuegoAdivina();
        juego2.iniciar();
        juego2.jugar();
        juego2.finalizar();
    }

}
