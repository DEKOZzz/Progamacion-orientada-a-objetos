package p117_Telefono;

public class Telefono implements Gps,Radio,Internet {
    public void obtenerCoordenadas(){
        System.out.println("Obteniendo coordenadas ...");
    }

    public void detenerRadio(){
        System.out.println("Deteniendo radio...");
    }
    public void iniciarRadio(){
        System.out.println("Iniciando radio...");
    }

    public void iniciarWifi(){
        System.out.println("Iniciando Wi-Fi...");
    }

    public void navegarWeb(){
        System.out.println("Navegando por la web...");
    }

    public void detenerWifi(){
        System.out.println("Deteniendo Wi-Fi...");
    }
}
