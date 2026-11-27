
package uni1a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class PeliculaTest {

    @Test
    public void comprobarConstructor() {

        Pelicula pelicula = new Pelicula(
                "Avatar", 120, "Ciencia ficción", "Disney");

        assertEquals("Avatar", pelicula.getTitulo());
        assertEquals(120, pelicula.getDuracionEnMinutos());
        assertEquals("Ciencia ficción", pelicula.getGenero());
        assertEquals("Disney", pelicula.getEstudio());
    }

    @Test
    public void comprobarIdentificador() {

        Pelicula pelicula = new Pelicula(
                25, "Titanic", 180, "Romance", "Paramount");

        assertEquals(25, pelicula.getId());
    }

    @Test
    public void comprobarAgregarActor() {

        Pelicula pelicula = new Pelicula(
                "Avatar", 120, "Ciencia ficción", "Disney");

        Actor actor = new Actor(
                "Ana Peña", "Ecuatoriana", 30);

        pelicula.agregarActor(actor);

        assertEquals(1, pelicula.getActores().size());
        assertSame(actor, pelicula.getActores().get(0));
    }

    @Test
    public void comprobarEliminarActor() {

        Pelicula pelicula = new Pelicula(
                "Avatar", 120, "Ciencia ficción", "Disney");

        Actor actor = new Actor(
                "Ana Peña", "Ecuatoriana", 30);

        pelicula.agregarActor(actor);
        pelicula.eliminarActor(actor);

        assertTrue(pelicula.getActores().isEmpty());
    }

    @Test
    public void comprobarEstudioPredeterminado() {

        Pelicula pelicula = new Pelicula(
                "Avatar", 120, "Ciencia ficción", null);

        assertEquals("Independiente", pelicula.getEstudio());
    }

    @Test
    public void comprobarListaNoModificable() {

        Pelicula pelicula = new Pelicula(
                "Avatar", 120, "Ciencia ficción", "Disney");

        assertThrows(
                UnsupportedOperationException.class,
                () -> pelicula.getActores().clear()
        );
    }
}
