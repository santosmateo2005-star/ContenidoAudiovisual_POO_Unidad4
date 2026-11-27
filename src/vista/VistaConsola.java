
package vista;

import java.util.List;

import uni1a.ContenidoAudiovisual;
import util.EntradaConsola;

public class VistaConsola {

    public void mostrarMenu() {

        System.out.println("\n======================================");
        System.out.println("       SISTEMA DE GESTIÓN AUDIOVISUAL");
        System.out.println("======================================");
        System.out.println("1. Registrar película");
        System.out.println("2. Registrar serie de televisión");
        System.out.println("3. Registrar documental");
        System.out.println("4. Registrar podcast");
        System.out.println("5. Registrar curso online");
        System.out.println("6. Mostrar todos los contenidos");
        System.out.println("7. Buscar contenido por ID");
        System.out.println("8. Eliminar un contenido");
        System.out.println("0. Salir");
        System.out.println("======================================");
    }

    public int solicitarOpcion() {
        return EntradaConsola.solicitarEntero(
                "Seleccione una opción: ");
    }

    public String solicitarCadena(String mensaje) {
        return EntradaConsola.solicitarCadena(mensaje);
    }

    public int solicitarEntero(String mensaje) {
        return EntradaConsola.solicitarEntero(mensaje);
    }

    public int solicitarMayorACero(String mensaje) {
        return EntradaConsola.solicitarMayorACero(mensaje);
    }

    public int solicitarNoNegativo(String mensaje) {
        return EntradaConsola.solicitarNoNegativo(mensaje);
    }

    public void mostrarMensaje(String mensaje) {
        System.out.println(mensaje);
    }

    public void mostrarError(String mensaje) {
        System.err.println(mensaje);
    }

    public void mostrarContenido(ContenidoAudiovisual contenido) {

        if (contenido == null) {
            mostrarMensaje("Contenido no encontrado.");
            return;
        }

        contenido.mostrarDetalles();
    }

    public void mostrarCatalogo(
            List<ContenidoAudiovisual> contenidos) {

        if (contenidos == null || contenidos.isEmpty()) {
            mostrarMensaje(
                    "No existen contenidos registrados.");
            return;
        }

        for (ContenidoAudiovisual contenido : contenidos) {
            contenido.mostrarDetalles();
            mostrarMensaje("--------------------------------");
        }
    }
}
