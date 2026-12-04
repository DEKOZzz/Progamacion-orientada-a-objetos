package p141_Archivos6;

import java.io.DataInputStream;
import java.io.DataOutputStream;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Scanner;

public class p141_Archivos6 {
    static Scanner sc = new Scanner(System.in);
    static ArrayList<String> datos = new ArrayList<>();
    static String archivo = "nombres.dat";

    public static void main(String[] args) {
        int op;
        do {
            System.out.println("\033[H\033[2J\033[3J");
            System.out.println("\n --- procesamiento de datos --- "
                    + "\n [1] Capturar datos"
                    + "\n [2] Grabar en archivos"
                    + "\n [3] Leer de archivos"
                    + "\n [4] Mostrar datos"
                    + "\n [5] Salir"
                    + "\n Elige una opcion");

            op = sc.nextInt();
            sc.nextLine();

            switch (op) {
                case 1:
                    capturar();
                    break;
                case 2:
                    grabar();
                    break;
                case 3:
                    leer();
                    break;
                case 4:
                    mostrar();
                    break;
                case 5:
                    System.out.println("Saliendo...");
                    continue;
                default:
                    System.out.println("\n Opcion no valida");
            }

            if (op != 5) {
                System.out.println("\n Presione <Enter> para continuar...");
                sc.nextLine();
            }
        } while (op != 5);
    }

    static void capturar() {
        System.out.println("\n Escribe datos (<Enter> vacio para terminar):");
        String linea;
        while (!(linea = sc.nextLine()).isEmpty()) {
            datos.add(linea);
        }
    }

    static void grabar() {
        if (datos.isEmpty()) {
            System.out.println("\n No hay datos para grabar");
            return;
        }

        try (DataOutputStream dos = new DataOutputStream(new FileOutputStream(archivo))) {
            dos.writeInt(datos.size());
            for (String dato : datos) {
                dos.writeUTF(dato);
            }
            System.out.println("\n Datos grabados con exito.");
        } catch (IOException e) {
            System.out.println("\n Error al grabar: " + e.getMessage());
        }
    }

    static void leer() {
        try (DataInputStream dis = new DataInputStream(new FileInputStream(archivo))) {
            datos.clear();
            int total = dis.readInt();
            for (int i = 0; i < total; i++) {
                datos.add(dis.readUTF());
            }
            System.out.println("\n Datos cargados con exito.");
        } catch (IOException e) {
            System.out.println("\n Error al leer archivo: " + e.getMessage());
        }
    }

    static void mostrar() {
        if (datos.isEmpty()) {
            System.out.println("\n No hay datos para mostrar.");
            return;
        }

        System.out.println("\n Datos registrados");
        for (String dato : datos) {
            System.out.println("- " + dato);
        }
    }
}
