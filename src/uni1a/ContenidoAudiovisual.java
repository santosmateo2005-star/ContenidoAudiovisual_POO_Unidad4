
package uni1a;

public abstract class ContenidoAudiovisual {

    private static int contar = 0;

    private String titulo;
    private int duracionEnMinutos;
    private String genero;
    private int id;

    // Constructor utilizado para crear contenidos nuevos.
    public ContenidoAudiovisual(
            String titulo,
            int duracionEnMinutos,
            String genero) {

        this(contar, titulo, duracionEnMinutos, genero);
    }

    // Constructor utilizado para recuperar contenidos desde CSV.
    public ContenidoAudiovisual(
            int id,
            String titulo,
            int duracionEnMinutos,
            String genero) {

        if (id < 0) {
            throw new IllegalArgumentException(
                    "El identificador no puede ser negativo.");
        }

        this.id = id;
        this.titulo = titulo;
        this.duracionEnMinutos = duracionEnMinutos;
        this.genero = genero;

        // Evita repetir identificadores después de recuperar datos.
        if (contar <= id) {
            contar = id + 1;
        }
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public int getDuracionEnMinutos() {
        return duracionEnMinutos;
    }

    public void setDuracionEnMinutos(int duracionEnMinutos) {
        this.duracionEnMinutos = duracionEnMinutos;
    }

    public String getGenero() {
        return genero;
    }

    public void setGenero(String genero) {
        this.genero = genero;
    }

    public int getId() {
        return id;
    }

    public abstract void mostrarDetalles();
}
