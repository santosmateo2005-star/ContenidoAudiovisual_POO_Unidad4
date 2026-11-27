
package uni1a;

import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

public class SerieDeTV extends ContenidoAudiovisual {

    private final List<Temporada> listaTemporadas =
            new LinkedList<>();

    // Constructor para crear una serie nueva.
    public SerieDeTV(
            String titulo,
            int duracion,
            String genero) {

        super(titulo, duracion, genero);
    }

    // Constructor para recuperar una serie desde CSV.
    public SerieDeTV(
            int id,
            String titulo,
            int duracion,
            String genero) {

        super(id, titulo, duracion, genero);
    }

    // Agrega una temporada utilizando sus datos.
    public void agregarTemporada(
            int numeroTemporada,
            int añoEstreno,
            int cantidadEpisodios) {

        if (numeroTemporada <= 0
                || añoEstreno <= 1900
                || cantidadEpisodios <= 0) {

            System.out.println(
                    "Los datos de la temporada no son válidos.");
            return;
        }

        Temporada nuevaTemporada = new Temporada(
                numeroTemporada,
                añoEstreno,
                cantidadEpisodios);

        if (agregarTemporada(nuevaTemporada)) {
            System.out.println(
                    "Temporada agregada correctamente.");
        } else {
            System.out.println(
                    "La temporada ya existe o los datos no son válidos.");
        }
    }

    // Agrega una temporada existente.
    public boolean agregarTemporada(Temporada temporada) {

        if (temporada == null) {
            return false;
        }

        if (temporada.getNumeroTemporada() <= 0
                || temporada.getAñoEstreno() <= 1900
                || temporada.getNumeroEpisodios() <= 0) {
            return false;
        }

        boolean yaExiste = listaTemporadas.stream()
                .anyMatch(actual ->
                        actual.getNumeroTemporada()
                        == temporada.getNumeroTemporada());

        if (yaExiste) {
            return false;
        }

        listaTemporadas.add(temporada);
        return true;
    }

    // Elimina una temporada mediante su numero.
    public void eliminarTemporada(int numeroTemporada) {

        boolean eliminada = listaTemporadas.removeIf(
                temporada ->
                        temporada.getNumeroTemporada()
                        == numeroTemporada);

        if (eliminada) {
            System.out.println(
                    "Temporada eliminada correctamente.");
        } else {
            System.out.println(
                    "No se encontró la temporada indicada.");
        }
    }

    // Devuelve la cantidad de temporadas.
    public int getTemporadas() {
        return listaTemporadas.size();
    }

    // Devuelve una lista que no puede modificarse externamente.
    public List<Temporada> getListaTemporadas() {
        return Collections.unmodifiableList(listaTemporadas);
    }

    // Muestra la informacion completa de la serie.
    @Override
    public void mostrarDetalles() {

        StringBuilder detalles = new StringBuilder();

        detalles.append("Detalles de la serie de televisión:\n")
                .append("ID: ").append(getId()).append("\n")
                .append("Título: ").append(getTitulo()).append("\n")
                .append("Duración en minutos: ")
                .append(getDuracionEnMinutos()).append("\n")
                .append("Género: ").append(getGenero()).append("\n")
                .append("Cantidad de temporadas: ")
                .append(getTemporadas()).append("\n\n")
                .append("Información de las temporadas:\n");

        System.out.println(detalles);

        if (listaTemporadas.isEmpty()) {

            System.out.println(
                    "No hay temporadas registradas.");

        } else {

            for (Temporada temporada : listaTemporadas) {
                temporada.mostrarInformacion();
                System.out.println("-------------------------");
            }
        }

        System.out.println();
    }
}
