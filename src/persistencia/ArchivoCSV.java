
package persistencia;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;

/**
 * Gestiona la lectura y escritura de archivos CSV.
 * Utiliza UTF-8 para conservar caracteres especiales.
 */
public final class ArchivoCSV {

    private ArchivoCSV() {
        // Evita crear instancias de esta clase.
    }

    // Lee las filas de un archivo CSV.
    public static List<List<String>> leer(Path archivo)
            throws IOException {

        if (archivo == null) {
            throw new IllegalArgumentException(
                    "La ruta del archivo no puede ser nula.");
        }

        List<List<String>> filas = new ArrayList<>();

        if (!Files.exists(archivo)) {
            return filas;
        }

        try (BufferedReader lector = Files.newBufferedReader(
                archivo, StandardCharsets.UTF_8)) {

            String linea;
            int numeroLinea = 0;

            while ((linea = lector.readLine()) != null) {

                numeroLinea++;

                if (linea.isEmpty()) {
                    continue;
                }

                try {
                    filas.add(separarCampos(linea));

                } catch (IllegalArgumentException excepcion) {

                    throw new IOException(
                            "CSV inválido en " + archivo
                            + ", línea " + numeroLinea + ": "
                            + excepcion.getMessage(),
                            excepcion);
                }
            }
        }

        return filas;
    }

    // Escribe todas las filas en un archivo CSV.
    public static void escribir(
            Path archivo,
            List<List<String>> filas) throws IOException {

        if (archivo == null) {
            throw new IllegalArgumentException(
                    "La ruta del archivo no puede ser nula.");
        }

        if (filas == null) {
            throw new IllegalArgumentException(
                    "La lista de filas no puede ser nula.");
        }

        Path carpeta = archivo.getParent();

        if (carpeta != null) {
            Files.createDirectories(carpeta);
        }

        try (BufferedWriter escritor = Files.newBufferedWriter(
                archivo,
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE,
                StandardOpenOption.TRUNCATE_EXISTING,
                StandardOpenOption.WRITE)) {

            for (List<String> fila : filas) {

                if (fila == null) {
                    throw new IllegalArgumentException(
                            "Una fila CSV no puede ser nula.");
                }

                for (int indice = 0;
                        indice < fila.size();
                        indice++) {

                    if (indice > 0) {
                        escritor.write(',');
                    }

                    escritor.write(escapar(fila.get(indice)));
                }

                escritor.newLine();
            }
        }
    }

    // Prepara los valores para guardarlos en formato CSV.
    private static String escapar(String valor) {

        if (valor == null) {
            return "";
        }

        String normalizado = valor
                .replace('\r', ' ')
                .replace('\n', ' ');

        boolean necesitaComillas =
                normalizado.contains(",")
                || normalizado.contains("\"");

        if (!necesitaComillas) {
            return normalizado;
        }

        return "\""
                + normalizado.replace("\"", "\"\"")
                + "\"";
    }

    // Separa correctamente las columnas de una fila CSV.
    private static List<String> separarCampos(String linea) {

        List<String> campos = new ArrayList<>();

        StringBuilder campo = new StringBuilder();

        boolean dentroDeComillas = false;
        boolean comillaCerrada = false;

        for (int indice = 0;
                indice < linea.length();
                indice++) {

            char caracter = linea.charAt(indice);

            if (dentroDeComillas) {

                if (caracter == '"') {

                    if (indice + 1 < linea.length()
                            && linea.charAt(indice + 1) == '"') {

                        campo.append('"');
                        indice++;

                    } else {

                        dentroDeComillas = false;
                        comillaCerrada = true;
                    }

                } else {

                    campo.append(caracter);
                }

                continue;
            }

            if (comillaCerrada) {

                if (caracter != ',') {
                    throw new IllegalArgumentException(
                            "Hay caracteres después de cerrar un campo entre comillas.");
                }

                campos.add(campo.toString());
                campo.setLength(0);
                comillaCerrada = false;

            } else if (caracter == ',') {

                campos.add(campo.toString());
                campo.setLength(0);

            } else if (caracter == '"') {

                if (campo.length() != 0) {
                    throw new IllegalArgumentException(
                            "Una comilla solo puede iniciar un campo.");
                }

                dentroDeComillas = true;

            } else {

                campo.append(caracter);
            }
        }

        if (dentroDeComillas) {
            throw new IllegalArgumentException(
                    "Hay comillas sin cerrar.");
        }

        campos.add(campo.toString());

        return campos;
    }
}
