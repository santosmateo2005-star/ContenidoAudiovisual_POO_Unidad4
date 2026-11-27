
package uni1a;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class DocumentalTest {

    @Test
    public void comprobarConstructor() {

        Documental documental = new Documental(
                "Cosmos", 50, "Ciencia", "Astronomía");

        assertEquals("Cosmos", documental.getTitulo());
        assertEquals(50, documental.getDuracionEnMinutos());
        assertEquals("Ciencia", documental.getGenero());
        assertEquals("Astronomía", documental.getTema());
    }

    @Test
    public void comprobarIdentificador() {

        Documental documental = new Documental(
                40, "Nuestro Planeta", 60,
                "Naturaleza", "Medio ambiente");

        assertEquals(40, documental.getId());
    }

    @Test
    public void comprobarAgregarInvestigador() {

        Documental documental = new Documental(
                "Cosmos", 50, "Ciencia", "Astronomía");

        Investigador investigador = new Investigador(
                "Juan Pérez", "Astronomía", "UPS");

        documental.agregarInvestigador(investigador);

        assertEquals(1, documental.getInvestigadores().size());

        assertSame(
                investigador,
                documental.getInvestigadores().get(0));
    }

    @Test
    public void comprobarEliminarInvestigador() {

        Documental documental = new Documental(
                "Cosmos", 50, "Ciencia", "Astronomía");

        Investigador investigador = new Investigador(
                "Juan Pérez", "Astronomía", "UPS");

        documental.agregarInvestigador(investigador);
        documental.eliminarInvestigador(investigador);

        assertTrue(documental.getInvestigadores().isEmpty());
    }

    @Test
    public void comprobarTemaPredeterminado() {

        Documental documental = new Documental(
                "Cosmos", 50, "Ciencia", null);

        assertEquals("General", documental.getTema());
    }

    @Test
    public void comprobarListaNoModificable() {

        Documental documental = new Documental(
                "Cosmos", 50, "Ciencia", "Astronomía");

        assertThrows(
                UnsupportedOperationException.class,
                () -> documental.getInvestigadores().clear()
        );
    }

    @Test
    public void comprobarInvestigadorNulo() {

        Documental documental = new Documental(
                "Cosmos", 50, "Ciencia", "Astronomía");

        documental.agregarInvestigador(null);

        assertTrue(documental.getInvestigadores().isEmpty());
    }
}
