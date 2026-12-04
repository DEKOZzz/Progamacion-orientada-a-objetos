package parcial01;
/*
 * Programa: p080_SimuladorFinanciero
 * Materia:  Programación Orientada a Objetos 1 y Laboratorio
 * Autor:    Diego
 * Fecha:    18/09/2026
 *
 * Descripción: Aplicación de consola para la Cooperativa Universitaria
 * "Crece con Nosotros". Permite simular un plan de ahorro programado, una
 * inversión a plazo fijo (interés compuesto) y clasificar el perfil de
 * inversionista de una persona.
 */

import java.util.Scanner;

public class p080_SimuladorFinanciero {

    // Monto mínimo para poder ser elegible como inversionista
    static final double MONTO_MINIMO = 1000;

    /**
     * Calcula el monto final de un plan de ahorro programado.
     * Cada mes se suma la aportación y luego se aplica el interés mensual
     * (tasa anual entre 12) sobre todo lo acumulado.
     *
     * @param aportacion dinero que se ahorra cada mes (debe ser mayor a 0)
     * @param meses      número de meses del plan (debe ser mayor a 0)
     * @param tasaAnual  tasa de interés anual en porcentaje, ej. 5 = 5% (mayor a 0)
     * @return monto final acumulado, o -1 si algún dato no es válido
     */
    public static double calcularAhorro(double aportacion, int meses, double tasaAnual) {
        if (aportacion <= 0 || meses <= 0 || tasaAnual <= 0) {
            return -1;
        }

        double tasaMensual = tasaAnual / 100 / 12; // ej. 12% anual -> 0.01 mensual
        double saldo = 0;

        for (int mes = 1; mes <= meses; mes++) {
            saldo = saldo + aportacion;      // entra la aportación del mes
            saldo = saldo * (1 + tasaMensual); // se aplica el interés del mes
        }

        return saldo;
    }

    /**
     * Calcula el monto final de una inversión a plazo fijo con interés
     * compuesto usando la fórmula M = C * (1 + r/100)^t.
     *
     * @param capital dinero que se invierte al inicio (debe ser mayor a 0)
     * @param tasa    tasa de interés anual en porcentaje, ej. 5 = 5% (mayor a 0)
     * @param anios   plazo de la inversión en años (debe ser mayor a 0)
     * @return monto final de la inversión, o -1 si algún dato no es válido
     */
    public static double calcularInteresCompuesto(double capital, double tasa, int anios) {
        if (capital <= 0 || tasa <= 0 || anios <= 0) {
            return -1;
        }

        return capital * Math.pow(1 + tasa / 100, anios);
    }

    /**
     * Determina el perfil de inversionista según la edad y el monto disponible.
     * - No elegible: monto menor al mínimo o menor de edad
     * - Agresivo:    menor de 30 años y monto mayor a 10,000
     * - Conservador: mayor de 50 años
     * - Moderado:    cualquier otro caso
     *
     * @param edad  edad de la persona en años
     * @param monto capital disponible para invertir
     * @return "Conservador", "Moderado", "Agresivo" o "No elegible"
     */
    public static String obtenerPerfil(int edad, double monto) {
        if (monto < MONTO_MINIMO || edad < 18) {
            return "No elegible";
        } else if (edad < 30 && monto > 10000) {
            return "Agresivo";
        } else if (edad > 50) {
            return "Conservador";
        } else {
            return "Moderado";
        }
    }

    /**
     * Muestra el menú principal en pantalla.
     */
    public static void mostrarMenu() {
        System.out.println();
        System.out.println("===== SIMULADOR FINANCIERO =====");
        System.out.println("1. Plan de Ahorro Programado");
        System.out.println("2. Proyección de Inversión a Plazo Fijo");
        System.out.println("3. Clasificador de Perfil de Inversionista");
        System.out.println("4. Salir");
        System.out.println("================================");
    }

    /**
     * Lee un número decimal desde el teclado. Se lee como texto para evitar
     * problemas con el buffer del Scanner y para que el programa no se caiga
     * si el usuario escribe letras.
     *
     * @param sc      Scanner ya creado en el main
     * @param mensaje texto que se le muestra al usuario
     * @return el número escrito, o -1 si lo que escribió no es un número
     */
    public static double leerDouble(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        String texto = sc.nextLine().trim().replace(',', '.');
        try {
            return Double.parseDouble(texto);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Lee un número entero desde el teclado.
     *
     * @param sc      Scanner ya creado en el main
     * @param mensaje texto que se le muestra al usuario
     * @return el número escrito, o -1 si lo que escribió no es un entero
     */
    public static int leerEntero(Scanner sc, String mensaje) {
        System.out.print(mensaje);
        String texto = sc.nextLine().trim();
        try {
            return Integer.parseInt(texto);
        } catch (NumberFormatException e) {
            return -1;
        }
    }

    /**
     * Método principal: muestra el menú en un ciclo do-while y con un
     * switch-case ejecuta la opción elegida hasta que el usuario decida salir.
     */
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;

        do {
            mostrarMenu();
            opcion = leerEntero(sc, "Elige una opción: ");

            switch (opcion) {
                case 1:
                    System.out.println("\n--- Plan de Ahorro Programado ---");
                    double aportacion = leerDouble(sc, "Aportación mensual: $");
                    int meses = leerEntero(sc, "Número de meses: ");
                    double tasaAhorro = leerDouble(sc, "Tasa de interés anual (%): ");

                    if (aportacion <= 0 || meses <= 0 || tasaAhorro <= 0) {
                        System.out.println("Error: la aportación, los meses y la tasa deben ser mayores a cero.");
                    } else {
                        double montoAhorro = calcularAhorro(aportacion, meses, tasaAhorro);
                        System.out.printf("Después de %d meses tendrás: $%.2f%n", meses, montoAhorro);
                    }
                    break;

                case 2:
                    System.out.println("\n--- Inversión a Plazo Fijo ---");
                    double capital = leerDouble(sc, "Capital inicial: $");
                    double tasa = leerDouble(sc, "Tasa de interés anual (%): ");
                    int anios = leerEntero(sc, "Plazo en años: ");

                    if (capital <= 0 || tasa <= 0 || anios <= 0) {
                        System.out.println("Error: el capital, la tasa y los años deben ser mayores a cero.");
                    } else {
                        double montoFinal = calcularInteresCompuesto(capital, tasa, anios);
                        System.out.printf("Después de %d años tendrás: $%.2f%n", anios, montoFinal);
                    }
                    break;

                case 3:
                    System.out.println("\n--- Perfil de Inversionista ---");
                    int edad = leerEntero(sc, "Edad: ");
                    double monto = leerDouble(sc, "Capital disponible: $");

                    if (edad <= 0 || monto <= 0) {
                        System.out.println("Error: la edad y el capital deben ser mayores a cero.");
                    } else {
                        String perfil = obtenerPerfil(edad, monto);
                        System.out.println("Tu perfil de inversionista es: " + perfil);
                    }
                    break;

                case 4:
                    System.out.println("Gracias por usar el simulador. ¡Hasta luego!");
                    break;

                default:
                    System.out.println("Opción no válida, elige un número del 1 al 4.");
            }
        } while (opcion != 4);

        sc.close();
    }
}