
package uni1a;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class Pelicula extends ContenidoAudiovisual {

    private final List<Actor> actores = new LinkedList<>();
    private String estudio;

    // Constructor para películas nuevas.
    public Pelicula(String tit, int duracion,
                    String gen, String est) {

        super(tit, duracion, gen);
        setEstudio(est);
    }

    // Constructor para recuperar películas desde CSV.
    public Pelicula(int id, String tit, int duracion,
                    String gen, String est) {

        super(id, tit, duracion, gen);
        setEstudio(est);
    }

    public void agregarActor(Actor nuevoActor) {
        if (nuevoActor != null && !actores.contains(nuevoActor)) {
            actores.add(nuevoActor);
        }
    }

    public void eliminarActor(Actor actorAEliminar) {
        if (actorAEliminar != null) {
            actores.remove(actorAEliminar);
        }
    }

    public List<Actor> getActores() {
        return Collections.unmodifiableList(actores);
    }

    public String getEstudio() {
        return estudio;
    }

    public void setEstudio(String nuevoEstudio) {
        estudio = nuevoEstudio != null
                ? nuevoEstudio.trim() : "Independiente";
    }

    @Override
    public void mostrarDetalles() {
        System.out.println("Detalles de la película:");
        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println("Duración: " + getDuracionEnMinutos());
        System.out.println("Género: " + getGenero());
        System.out.println("Estudio: " + estudio);
        System.out.println("Actores participantes:");

        if (actores.isEmpty()) {
            System.out.println("No hay actores registrados.");
        } else {
            for (Actor actor : actores) {
                actor.mostrarInformacion();
            }
        }
    }
}
