
package uni1a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class SerieDeTVTest {

    @Test
    public void comprobarConstructor() {

        SerieDeTV serie = new SerieDeTV(
                "Breaking Bad", 45, "Drama");

        assertEquals("Breaking Bad", serie.getTitulo());
        assertEquals(45, serie.getDuracionEnMinutos());
        assertEquals("Drama", serie.getGenero());
    }

    @Test
    public void comprobarIdentificador() {

        SerieDeTV serie = new SerieDeTV(
                30, "Dark", 50, "Ciencia ficción");

        assertEquals(30, serie.getId());
    }

    @Test
    public void comprobarAgregarTemporada() {

        SerieDeTV serie = new SerieDeTV(
                "Dark", 50, "Ciencia ficción");

        Temporada temporada = new Temporada(1, 2020, 8);

        assertTrue(serie.agregarTemporada(temporada));
        assertEquals(1, serie.getTemporadas());
    }

    @Test
    public void comprobarTemporadaDuplicada() {

        SerieDeTV serie = new SerieDeTV(
                "Dark", 50, "Ciencia ficción");

        Temporada primera = new Temporada(1, 2020, 8);
        Temporada segunda = new Temporada(1, 2021, 10);

        assertTrue(serie.agregarTemporada(primera));
        assertFalse(serie.agregarTemporada(segunda));

        assertEquals(1, serie.getTemporadas());
    }

    @Test
    public void comprobarDatosTemporada() {

        SerieDeTV serie = new SerieDeTV(
                "Dark", 50, "Ciencia ficción");

        Temporada temporada = new Temporada(2, 2021, 8);

        serie.agregarTemporada(temporada);

        Temporada recuperada =
                serie.getListaTemporadas().get(0);

        assertEquals(2, recuperada.getNumeroTemporada());
        assertEquals(2021, recuperada.getAñoEstreno());
        assertEquals(8, recuperada.getNumeroEpisodios());
    }

    @Test
    public void comprobarListaNoModificable() {

        SerieDeTV serie = new SerieDeTV(
                "Dark", 50, "Ciencia ficción");

        assertThrows(
                UnsupportedOperationException.class,
                () -> serie.getListaTemporadas().clear()
        );
    }

    @Test
    public void comprobarTemporadaNula() {

        SerieDeTV serie = new SerieDeTV(
                "Dark", 50, "Ciencia ficción");

        assertFalse(serie.agregarTemporada((Temporada) null));
        assertEquals(0, serie.getTemporadas());
    }
}
