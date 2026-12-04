package p131_MiExcepcion;

public class FueraDeRango extends Exception {
    public FueraDeRango(String mensaje) {
        super(mensaje);
    }
}
