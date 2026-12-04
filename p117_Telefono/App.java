package p117_Telefono;

public class App {
    public static void main(String[] args) {
        Telefono miTelefono = new Telefono();

        miTelefono.obtenerCoordenadas();
        miTelefono.iniciarRadio();
        miTelefono.detenerRadio();
        miTelefono.iniciarWifi();
        miTelefono.navegarWeb();
        miTelefono.detenerWifi();
    }
}
