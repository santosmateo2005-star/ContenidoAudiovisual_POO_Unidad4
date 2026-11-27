
package uni1a;

public class Podcast extends ContenidoAudiovisual {

    private String nombrePresentador;
    private String tematica;
    private int numeroEpisodios;
    private String plataforma;

    // Constructor para registrar un podcast nuevo.
    public Podcast(
            String titulo,
            int duracionEnMinutos,
            String genero,
            String nombrePresentador,
            String tematica,
            int numeroEpisodios,
            String plataforma) {

        super(titulo, duracionEnMinutos, genero);

        setNombrePresentador(nombrePresentador);
        setTematica(tematica);
        setNumeroEpisodios(numeroEpisodios);
        setPlataforma(plataforma);
    }

    // Constructor para recuperar un podcast desde CSV.
    public Podcast(
            int id,
            String titulo,
            int duracionEnMinutos,
            String genero,
            String nombrePresentador,
            String tematica,
            int numeroEpisodios,
            String plataforma) {

        super(id, titulo, duracionEnMinutos, genero);

        setNombrePresentador(nombrePresentador);
        setTematica(tematica);
        setNumeroEpisodios(numeroEpisodios);
        setPlataforma(plataforma);
    }

    public String getNombrePresentador() {
        return nombrePresentador;
    }

    public void setNombrePresentador(String nombrePresentador) {
        this.nombrePresentador =
                (nombrePresentador != null && !nombrePresentador.isBlank())
                ? nombrePresentador.trim()
                : "Sin presentador";
    }

    public String getTematica() {
        return tematica;
    }

    public void setTematica(String tematica) {
        this.tematica =
                (tematica != null && !tematica.isBlank())
                ? tematica.trim()
                : "General";
    }

    public int getNumeroEpisodios() {
        return numeroEpisodios;
    }

    public void setNumeroEpisodios(int numeroEpisodios) {

        this.numeroEpisodios =
                Math.max(0, numeroEpisodios);
    }

    public String getPlataforma() {
        return plataforma;
    }

    public void setPlataforma(String plataforma) {
        this.plataforma =
                (plataforma != null && !plataforma.isBlank())
                ? plataforma.trim()
                : "Sin plataforma";
    }

    // Publica un episodio nuevo.
    public void publicarEpisodio() {
        numeroEpisodios++;

        System.out.println(
                "Se ha publicado un nuevo episodio.");
    }

    // Muestra la tematica del podcast.
    public void mostrarTematica() {
        System.out.println("Temática: " + tematica);
    }

    // Muestra todos los detalles del podcast.
    @Override
    public void mostrarDetalles() {

        System.out.println(
                "\n----- INFORMACIÓN DEL PODCAST -----");

        System.out.println("ID: " + getId());
        System.out.println("Título: " + getTitulo());
        System.out.println(
                "Duración: " + getDuracionEnMinutos() + " minutos");
        System.out.println("Género: " + getGenero());

        System.out.println(
                "Presentador: " + nombrePresentador);

        System.out.println("Temática: " + tematica);

        System.out.println(
                "Número de episodios: " + numeroEpisodios);

        System.out.println("Plataforma: " + plataforma);

        System.out.println("-----------------------------------");
    }
}
