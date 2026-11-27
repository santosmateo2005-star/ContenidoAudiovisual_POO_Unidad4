
package uni1a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class CursoOnlineTest {

    @Test
    public void comprobarConstructor() {

        CursoOnline curso = new CursoOnline(
                "Java desde cero", 300, "Tecnología",
                "Carlos", "Programación", "Básico", 10);

        assertEquals("Java desde cero", curso.getTitulo());
        assertEquals(300, curso.getDuracionEnMinutos());
        assertEquals("Tecnología", curso.getGenero());
        assertEquals("Carlos", curso.getInstructor());
        assertEquals("Programación", curso.getAreaConocimiento());
        assertEquals("Básico", curso.getNivel());
        assertEquals(10, curso.getNumeroModulos());
    }

    @Test
    public void comprobarIdentificador() {

        CursoOnline curso = new CursoOnline(
                60, "Python", 200, "Tecnología",
                "María", "Informática", "Intermedio", 8);

        assertEquals(60, curso.getId());
    }

    @Test
    public void comprobarActualizarModulos() {

        CursoOnline curso = new CursoOnline(
                "Java", 300, "Tecnología",
                "Carlos", "Programación", "Básico", 10);

        curso.actualizarModulos(15);

        assertEquals(15, curso.getNumeroModulos());
    }

    @Test
    public void comprobarActualizacionInvalida() {

        CursoOnline curso = new CursoOnline(
                "Java", 300, "Tecnología",
                "Carlos", "Programación", "Básico", 10);

        curso.actualizarModulos(0);

        assertEquals(10, curso.getNumeroModulos());
    }

    @Test
    public void comprobarModificarInstructor() {

        CursoOnline curso = new CursoOnline(
                "Java", 300, "Tecnología",
                "Carlos", "Programación", "Básico", 10);

        curso.setInstructor("Andrés");

        assertEquals("Andrés", curso.getInstructor());
    }

    @Test
    public void comprobarModificarNivel() {

        CursoOnline curso = new CursoOnline(
                "Java", 300, "Tecnología",
                "Carlos", "Programación", "Básico", 10);

        curso.setNivel("Avanzado");

        assertEquals("Avanzado", curso.getNivel());
    }
}
