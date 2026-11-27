
package poo;

import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

import persistencia.RepositorioContenidoCSV;
import uni1a.*;

public class PruebaPersistenciaCSV {

    public static void main(String[] args) {

        try {
            List<ContenidoAudiovisual> contenidos =
                    new ArrayList<>();

            // Crear pelIcula y actor.
            Pelicula pelicula = new Pelicula(
                    "La película, edición Ñ",
                    120,
                    "Drama",
                    "Estudio Andino");

            pelicula.agregarActor(
                    new Actor("Ana Peña", "Ecuatoriana", 30));

            contenidos.add(pelicula);

            // Crear serie y temporada.
            SerieDeTV serie = new SerieDeTV(
                    "Serie Á", 45, "Ficción");

            serie.agregarTemporada(1, 2024, 8);
            contenidos.add(serie);

            // Crear documental e investigador.
            Documental documental = new Documental(
                    "El océano", 50,
                    "Ciencia", "Investigación marina");

            documental.agregarInvestigador(
                    new Investigador(
                            "José Núñez",
                            "Biología",
                            "UPS"));

            contenidos.add(documental);

            // Crear podcast.
            contenidos.add(new Podcast(
                    "Café", 35, "Cultura",
                    "María", "Arte", 12, "Spotify"));

            // Crear curso online.
            contenidos.add(new CursoOnline(
                    "Java", 300, "Tecnología",
                    "Luis", "Programación",
                    "Intermedio", 8));

            // Guardar informacion.
            RepositorioContenidoCSV repositorio =
                    new RepositorioContenidoCSV(
                            Paths.get("data_prueba_csv"));

            repositorio.guardarTodos(contenidos);

            System.out.println("DATOS GUARDADOS.");

            // Recuperar informacion.
            List<ContenidoAudiovisual> recuperados =
                    repositorio.cargarTodos();

            if (recuperados.size() != 5) {
                throw new AssertionError(
                        "Cantidad incorrecta de contenidos.");
            }

            if (!((Pelicula) recuperados.get(0))
                    .getActores().get(0)
                    .getNombre().equals("Ana Peña")) {
                throw new AssertionError("Actor incorrecto.");
            }

            if (((SerieDeTV) recuperados.get(1))
                    .getListaTemporadas().size() != 1) {
                throw new AssertionError("Temporada incorrecta.");
            }

            if (((Documental) recuperados.get(2))
                    .getInvestigadores().size() != 1) {
                throw new AssertionError("Investigador incorrecto.");
            }

            if (recuperados.get(0).getId()
                    != pelicula.getId()) {
                throw new AssertionError("ID no conservado.");
            }

            System.out.println(
                    "\nPERSISTENCIA CSV COMPROBADA.");

            System.out.println(
                    "Contenidos recuperados: "
                    + recuperados.size());

            for (ContenidoAudiovisual contenido : recuperados) {
                contenido.mostrarDetalles();
            }

        } catch (Exception excepcion) {

            System.err.println(
                    "Error en la prueba: "
                    + excepcion.getMessage());

            excepcion.printStackTrace();
        }
    }
}
