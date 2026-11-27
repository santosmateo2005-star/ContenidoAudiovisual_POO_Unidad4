
package persistencia;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

import uni1a.*;

public class RepositorioContenidoCSVTest {

    @TempDir
    Path carpetaTemporal;

    @Test
    public void comprobarGuardarYCargarContenidos()
            throws IOException {

        List<ContenidoAudiovisual> originales =
                new ArrayList<>();

        Pelicula pelicula = new Pelicula(
                101, "La película, edición Ñ",
                120, "Drama", "Estudio \"Ñ\"");

        pelicula.agregarActor(
                new Actor("Ana Peña", "Ecuatoriana", 30));

        originales.add(pelicula);

        SerieDeTV serie = new SerieDeTV(
                102, "Serie Á", 45, "Ficción");

        serie.agregarTemporada(1, 2024, 8);
        originales.add(serie);

        Documental documental = new Documental(
                103, "El océano", 50,
                "Ciencia", "Investigación marina");

        documental.agregarInvestigador(
                new Investigador(
                        "José Núñez", "Biología", "UPS"));

        originales.add(documental);

        originales.add(new Podcast(
                104, "Café", 35, "Cultura",
                "María", "Arte", 12, "Spotify"));

        originales.add(new CursoOnline(
                105, "Java", 300, "Tecnología",
                "Luis", "Programación",
                "Intermedio", 8));

        RepositorioContenidoCSV repositorio =
                new RepositorioContenidoCSV(carpetaTemporal);

        repositorio.guardarTodos(originales);

        List<ContenidoAudiovisual> recuperados =
                repositorio.cargarTodos();

        assertEquals(5, recuperados.size());

        // Comprobar película y actor.
        Pelicula peliculaRecuperada =
                (Pelicula) recuperados.get(0);

        assertEquals(101, peliculaRecuperada.getId());
        assertEquals(
                "La película, edición Ñ",
                peliculaRecuperada.getTitulo());

        assertEquals("Estudio \"Ñ\"",
                peliculaRecuperada.getEstudio());

        assertEquals("Ana Peña",
                peliculaRecuperada.getActores().get(0).getNombre());

        // Comprobar serie y temporada.
        SerieDeTV serieRecuperada =
                (SerieDeTV) recuperados.get(1);

        assertEquals(1, serieRecuperada.getTemporadas());

        assertEquals(2024,
                serieRecuperada.getListaTemporadas()
                        .get(0).getAñoEstreno());

        // Comprobar documental e investigador.
        Documental documentalRecuperado =
                (Documental) recuperados.get(2);

        assertEquals("Investigación marina",
                documentalRecuperado.getTema());

        assertEquals("José Núñez",
                documentalRecuperado.getInvestigadores()
                        .get(0).getNombre());

        // Comprobar podcast.
        Podcast podcastRecuperado =
                (Podcast) recuperados.get(3);

        assertEquals("María",
                podcastRecuperado.getNombrePresentador());

        assertEquals(12,
                podcastRecuperado.getNumeroEpisodios());

        // Comprobar curso.
        CursoOnline cursoRecuperado =
                (CursoOnline) recuperados.get(4);

        assertEquals("Programación",
                cursoRecuperado.getAreaConocimiento());

        assertEquals(8, cursoRecuperado.getNumeroModulos());
    }

    @Test
    public void comprobarCatalogoVacio() throws IOException {

        RepositorioContenidoCSV repositorio =
                new RepositorioContenidoCSV(carpetaTemporal);

        repositorio.guardarTodos(new ArrayList<>());

        assertTrue(repositorio.cargarTodos().isEmpty());
    }

    @Test
    public void comprobarListaNula() {

        RepositorioContenidoCSV repositorio =
                new RepositorioContenidoCSV(carpetaTemporal);

        assertThrows(
                IllegalArgumentException.class,
                () -> repositorio.guardarTodos(null)
        );
    }

    @Test
    public void comprobarArchivoConFormatoIncorrecto()
            throws IOException {

        Files.write(
                carpetaTemporal.resolve("contenidos.csv"),
                List.of(
                        "id,tipo,titulo,duracion,genero,dato1,dato2,dato3,dato4",
                        "1,PELICULA"
                ),
                StandardCharsets.UTF_8
        );

        RepositorioContenidoCSV repositorio =
                new RepositorioContenidoCSV(carpetaTemporal);

        assertThrows(
                IOException.class,
                () -> repositorio.cargarTodos()
        );
    }
}
