
package uni1a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class PodcastTest {

    @Test
    public void comprobarConstructor() {

        Podcast podcast = new Podcast(
                "Charlas de tecnología",
                40,
                "Tecnología",
                "Carlos",
                "Programación",
                15,
                "Spotify");

        assertEquals("Charlas de tecnología", podcast.getTitulo());
        assertEquals("Carlos", podcast.getNombrePresentador());
        assertEquals("Programación", podcast.getTematica());
        assertEquals(15, podcast.getNumeroEpisodios());
        assertEquals("Spotify", podcast.getPlataforma());
    }

    @Test
    public void comprobarIdentificador() {

        Podcast podcast = new Podcast(
                50, "Cultura", 35, "Educación",
                "María", "Historia", 20, "YouTube");

        assertEquals(50, podcast.getId());
    }

    @Test
    public void comprobarPublicarEpisodio() {

        Podcast podcast = new Podcast(
                "Charlas", 40, "Tecnología",
                "Carlos", "Programación", 15, "Spotify");

        podcast.publicarEpisodio();

        assertEquals(16, podcast.getNumeroEpisodios());
    }

    @Test
    public void comprobarActualizarEpisodios() {

        Podcast podcast = new Podcast(
                "Charlas", 40, "Tecnología",
                "Carlos", "Programación", 15, "Spotify");

        podcast.setNumeroEpisodios(25);

        assertEquals(25, podcast.getNumeroEpisodios());
    }

    @Test
    public void comprobarEpisodiosNegativos() {

        Podcast podcast = new Podcast(
                "Charlas", 40, "Tecnología",
                "Carlos", "Programación", 15, "Spotify");

        podcast.setNumeroEpisodios(-5);

        assertEquals(0, podcast.getNumeroEpisodios());
    }

    @Test
    public void comprobarValoresPredeterminados() {

        Podcast podcast = new Podcast(
                "Charlas", 40, "Tecnología",
                null, null, 0, null);

        assertEquals("Sin presentador",
                podcast.getNombrePresentador());

        assertEquals("General", podcast.getTematica());

        assertEquals("Sin plataforma", podcast.getPlataforma());
    }
}
