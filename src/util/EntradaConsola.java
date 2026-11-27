
package util;

import java.util.Scanner;

public final class EntradaConsola {

    private static final Scanner TECLADO =
            new Scanner(System.in);

    private EntradaConsola() {
    }

    public static String solicitarCadena(String mensaje) {

        while (true) {
            System.out.print(mensaje);

            String entrada = TECLADO.nextLine().trim();

            if (!entrada.isEmpty()) {
                return entrada;
            }

            System.out.println(
                    "Este campo no puede estar vacío.");
        }
    }

    public static int solicitarEntero(String mensaje) {

        while (true) {
            System.out.print(mensaje);

            String entrada = TECLADO.nextLine().trim();

            try {
                return Integer.parseInt(entrada);

            } catch (NumberFormatException excepcion) {
                System.out.println(
                        "Ingrese un número entero válido.");
            }
        }
    }

    public static int solicitarMayorACero(String mensaje) {

        while (true) {
            int valor = solicitarEntero(mensaje);

            if (valor > 0) {
                return valor;
            }

            System.out.println(
                    "El valor debe ser mayor que cero.");
        }
    }

    public static int solicitarNoNegativo(String mensaje) {

        while (true) {
            int valor = solicitarEntero(mensaje);

            if (valor >= 0) {
                return valor;
            }

            System.out.println(
                    "La cantidad no puede ser negativa.");
        }
    }
}
