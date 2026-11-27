
package uni1a;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Documental extends ContenidoAudiovisual {

    private final List<Investigador> investigadores =
            new LinkedList<>();

    private String tema;

    // Constructor para crear un documental nuevo.
    public Documental(
            String titulo,
            int duracion,
            String genero,
            String tema) {

        super(titulo, duracion, genero);
        setTema(tema);
    }

    // Constructor para recuperar un documental desde CSV.
    public Documental(
            int id,
            String titulo,
            int duracion,
            String genero,
            String tema) {

        super(id, titulo, duracion, genero);
        setTema(tema);
    }

    // Agrega un investigador al documental.
    public void agregarInvestigador(
            Investigador nuevoInvestigador) {

        if (nuevoInvestigador == null) {
            return;
        }

        if (!investigadores.contains(nuevoInvestigador)) {
            investigadores.add(nuevoInvestigador);
        }
    }

    // Elimina un investigador del documental.
    public void eliminarInvestigador(
            Investigador investigadorAEliminar) {

        if (investigadorAEliminar != null) {
            investigadores.remove(investigadorAEliminar);
        }
    }

    // Devuelve la lista de investigadores.
    public List<Investigador> getInvestigadores() {
        return Collections.unmodifiableList(investigadores);
    }

    public String getTema() {
        return tema;
    }

    public void setTema(String nuevoTema) {

        tema = (nuevoTema != null && !nuevoTema.isBlank())
                ? nuevoTema.trim()
                : "General";
    }

    // Muestra toda la informacion del documental.
    @Override
    public void mostrarDetalles() {

        StringBuilder detalles = new StringBuilder();

        detalles.append("Detalles del documental:\n")
                .append("ID: ").append(getId()).append("\n")
                .append("Título: ").append(getTitulo()).append("\n")
                .append("Duración en minutos: ")
                .append(getDuracionEnMinutos()).append("\n")
                .append("Género: ").append(getGenero()).append("\n")
                .append("Tema: ").append(getTema()).append("\n\n")
                .append("Investigadores participantes:");

        System.out.println(detalles);

        if (investigadores.isEmpty()) {

            System.out.println(
                    "No hay investigadores registrados.");

        } else {

            for (Investigador investigador : investigadores) {

                investigador.mostrarInformacion();

                System.out.println("-------------------------");
            }
        }

        System.out.println();
    }
}
