
package persistencia;

import java.io.IOException;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import uni1a.Actor;
import uni1a.ContenidoAudiovisual;
import uni1a.CursoOnline;
import uni1a.Documental;
import uni1a.Investigador;
import uni1a.Pelicula;
import uni1a.Podcast;
import uni1a.SerieDeTV;

public class RepositorioContenidoCSV {

    private static final String ARCHIVO_CONTENIDOS = "contenidos.csv";
    private static final String ARCHIVO_ACTORES = "actores.csv";
    private static final String ARCHIVO_TEMPORADAS = "temporadas.csv";
    private static final String ARCHIVO_INVESTIGADORES = "investigadores.csv";

    private final Path directorio;

    // Constructor predeterminado.
    public RepositorioContenidoCSV() {
        this(Paths.get("data"));
    }

    // Constructor que permite establecer una carpeta.
    public RepositorioContenidoCSV(Path directorio) {

        if (directorio == null) {
            throw new IllegalArgumentException(
                    "El directorio no puede ser nulo.");
        }

        this.directorio = directorio;
    }

    // Guarda todos los contenidos y sus relaciones.
    public void guardarTodos(
            List<ContenidoAudiovisual> contenidos)
            throws IOException {

        if (contenidos == null) {
            throw new IllegalArgumentException(
                    "La lista de contenidos no puede ser nula.");
        }

        List<List<String>> filasContenidos = new ArrayList<>();
        List<List<String>> filasActores = new ArrayList<>();
        List<List<String>> filasTemporadas = new ArrayList<>();
        List<List<String>> filasInvestigadores = new ArrayList<>();

        filasContenidos.add(fila(
                "id", "tipo", "titulo", "duracion",
                "genero", "dato1", "dato2", "dato3", "dato4"));

        filasActores.add(fila(
                "id_contenido", "nombre", "nacionalidad", "edad"));

        filasTemporadas.add(fila(
                "id_contenido", "numero_temporada",
                "anio_estreno", "numero_episodios"));

        filasInvestigadores.add(fila(
                "id_contenido", "nombre",
                "especialidad", "institucion"));

        for (ContenidoAudiovisual contenido : contenidos) {

            if (contenido == null) {
                continue;
            }

            String tipo;
            String dato1 = "";
            String dato2 = "";
            String dato3 = "";
            String dato4 = "";

            if (contenido instanceof Pelicula) {

                Pelicula pelicula = (Pelicula) contenido;
                tipo = "PELICULA";
                dato1 = pelicula.getEstudio();

                for (Actor actor : pelicula.getActores()) {

                    filasActores.add(fila(
                            texto(contenido.getId()),
                            actor.getNombre(),
                            actor.getNacionalidad(),
                            texto(actor.getEdad())));
                }

            } else if (contenido instanceof SerieDeTV) {

                SerieDeTV serie = (SerieDeTV) contenido;
                tipo = "SERIE";

                for (uni1a.Temporada temporada :
                        serie.getListaTemporadas()) {

                    filasTemporadas.add(fila(
                            texto(contenido.getId()),
                            texto(temporada.getNumeroTemporada()),
                            texto(temporada.getAñoEstreno()),
                            texto(temporada.getNumeroEpisodios())));
                }

            } else if (contenido instanceof Documental) {

                Documental documental = (Documental) contenido;
                tipo = "DOCUMENTAL";
                dato1 = documental.getTema();

                for (Investigador investigador :
                        documental.getInvestigadores()) {

                    filasInvestigadores.add(fila(
                            texto(contenido.getId()),
                            investigador.getNombre(),
                            investigador.getEspecialidad(),
                            investigador.getInstitucion()));
                }

            } else if (contenido instanceof Podcast) {

                Podcast podcast = (Podcast) contenido;
                tipo = "PODCAST";

                dato1 = podcast.getNombrePresentador();
                dato2 = podcast.getTematica();
                dato3 = texto(podcast.getNumeroEpisodios());
                dato4 = podcast.getPlataforma();

            } else if (contenido instanceof CursoOnline) {

                CursoOnline curso = (CursoOnline) contenido;
                tipo = "CURSO_ONLINE";

                dato1 = curso.getInstructor();
                dato2 = curso.getAreaConocimiento();
                dato3 = curso.getNivel();
                dato4 = texto(curso.getNumeroModulos());

            } else {

                throw new IOException(
                        "Tipo de contenido no reconocido: "
                        + contenido.getClass().getName());
            }

            filasContenidos.add(fila(
                    texto(contenido.getId()),
                    tipo,
                    contenido.getTitulo(),
                    texto(contenido.getDuracionEnMinutos()),
                    contenido.getGenero(),
                    dato1, dato2, dato3, dato4));
        }

        ArchivoCSV.escribir(
                directorio.resolve(ARCHIVO_CONTENIDOS),
                filasContenidos);

        ArchivoCSV.escribir(
                directorio.resolve(ARCHIVO_ACTORES),
                filasActores);

        ArchivoCSV.escribir(
                directorio.resolve(ARCHIVO_TEMPORADAS),
                filasTemporadas);

        ArchivoCSV.escribir(
                directorio.resolve(ARCHIVO_INVESTIGADORES),
                filasInvestigadores);
    }

    // Recupera todos los contenidos almacenados.
    public List<ContenidoAudiovisual> cargarTodos()
            throws IOException {

        List<ContenidoAudiovisual> contenidos = new ArrayList<>();

        Map<Integer, ContenidoAudiovisual> contenidosPorId =
                new HashMap<>();

        List<List<String>> filasContenidos = ArchivoCSV.leer(
                directorio.resolve(ARCHIVO_CONTENIDOS));

        for (int indice = 1;
                indice < filasContenidos.size();
                indice++) {

            List<String> fila = filasContenidos.get(indice);

            validarCantidad(
                    fila, 9, ARCHIVO_CONTENIDOS, indice + 1);

            try {

                int id = entero(fila.get(0));
                String tipo = fila.get(1);
                String titulo = fila.get(2);
                int duracion = entero(fila.get(3));
                String genero = fila.get(4);

                ContenidoAudiovisual contenido = crearContenido(
                        id, tipo, titulo, duracion, genero, fila);

                if (contenidosPorId.put(id, contenido) != null) {
                    throw new IllegalArgumentException(
                            "ID duplicado: " + id);
                }

                contenidos.add(contenido);

            } catch (RuntimeException excepcion) {

                throw errorFila(
                        ARCHIVO_CONTENIDOS,
                        indice + 1,
                        excepcion);
            }
        }

        cargarActores(contenidosPorId);
        cargarTemporadas(contenidosPorId);
        cargarInvestigadores(contenidosPorId);

        return contenidos;
    }

    // Crea el objeto correspondiente al tipo de contenido.
    private ContenidoAudiovisual crearContenido(
            int id,
            String tipo,
            String titulo,
            int duracion,
            String genero,
            List<String> fila) {

        switch (tipo) {

            case "PELICULA":
                return new Pelicula(
                        id, titulo, duracion, genero, fila.get(5));

            case "SERIE":
                return new SerieDeTV(
                        id, titulo, duracion, genero);

            case "DOCUMENTAL":
                return new Documental(
                        id, titulo, duracion, genero, fila.get(5));

            case "PODCAST":
                return new Podcast(
                        id, titulo, duracion, genero,
                        fila.get(5), fila.get(6),
                        entero(fila.get(7)), fila.get(8));

            case "CURSO_ONLINE":
                return new CursoOnline(
                        id, titulo, duracion, genero,
                        fila.get(5), fila.get(6),
                        fila.get(7), entero(fila.get(8)));

            default:
                throw new IllegalArgumentException(
                        "Tipo desconocido: " + tipo);
        }
    }

    // Recupera los actores.
    private void cargarActores(
            Map<Integer, ContenidoAudiovisual> contenidos)
            throws IOException {

        List<List<String>> filas = ArchivoCSV.leer(
                directorio.resolve(ARCHIVO_ACTORES));

        for (int indice = 1; indice < filas.size(); indice++) {

            List<String> fila = filas.get(indice);

            validarCantidad(
                    fila, 4, ARCHIVO_ACTORES, indice + 1);

            try {

                int id = entero(fila.get(0));

                ContenidoAudiovisual contenido =
                        buscarRelacion(contenidos, id);

                if (!(contenido instanceof Pelicula)) {
                    throw new IllegalArgumentException(
                            "El actor debe estar relacionado con una película.");
                }

                Actor actor = new Actor(
                        fila.get(1),
                        fila.get(2),
                        entero(fila.get(3)));

                ((Pelicula) contenido).agregarActor(actor);

            } catch (RuntimeException excepcion) {

                throw errorFila(
                        ARCHIVO_ACTORES, indice + 1, excepcion);
            }
        }
    }

    // Recupera las temporadas.
    private void cargarTemporadas(
            Map<Integer, ContenidoAudiovisual> contenidos)
            throws IOException {

        List<List<String>> filas = ArchivoCSV.leer(
                directorio.resolve(ARCHIVO_TEMPORADAS));

        for (int indice = 1; indice < filas.size(); indice++) {

            List<String> fila = filas.get(indice);

            validarCantidad(
                    fila, 4, ARCHIVO_TEMPORADAS, indice + 1);

            try {

                int id = entero(fila.get(0));

                ContenidoAudiovisual contenido =
                        buscarRelacion(contenidos, id);

                if (!(contenido instanceof SerieDeTV)) {
                    throw new IllegalArgumentException(
                            "La temporada debe estar relacionada con una serie.");
                }

                ((SerieDeTV) contenido).agregarTemporada(
                        entero(fila.get(1)),
                        entero(fila.get(2)),
                        entero(fila.get(3)));

            } catch (RuntimeException excepcion) {

                throw errorFila(
                        ARCHIVO_TEMPORADAS, indice + 1, excepcion);
            }
        }
    }

    // Recupera los investigadores.
    private void cargarInvestigadores(
            Map<Integer, ContenidoAudiovisual> contenidos)
            throws IOException {

        List<List<String>> filas = ArchivoCSV.leer(
                directorio.resolve(ARCHIVO_INVESTIGADORES));

        for (int indice = 1; indice < filas.size(); indice++) {

            List<String> fila = filas.get(indice);

            validarCantidad(
                    fila, 4, ARCHIVO_INVESTIGADORES, indice + 1);

            try {

                int id = entero(fila.get(0));

                ContenidoAudiovisual contenido =
                        buscarRelacion(contenidos, id);

                if (!(contenido instanceof Documental)) {
                    throw new IllegalArgumentException(
                            "El investigador debe estar relacionado con un documental.");
                }

                Investigador investigador = new Investigador(
                        fila.get(1),
                        fila.get(2),
                        fila.get(3));

                ((Documental) contenido)
                        .agregarInvestigador(investigador);

            } catch (RuntimeException excepcion) {

                throw errorFila(
                        ARCHIVO_INVESTIGADORES,
                        indice + 1,
                        excepcion);
            }
        }
    }

    // Busca un contenido por su ID.
    private ContenidoAudiovisual buscarRelacion(
            Map<Integer, ContenidoAudiovisual> contenidos,
            int id) {

        ContenidoAudiovisual contenido = contenidos.get(id);

        if (contenido == null) {
            throw new IllegalArgumentException(
                    "No existe el contenido con ID " + id);
        }

        return contenido;
    }

    // Verifica la cantidad de columnas.
    private static void validarCantidad(
            List<String> fila,
            int esperada,
            String archivo,
            int numeroFila) throws IOException {

        if (fila.size() != esperada) {
            throw new IOException(
                    "Formato incorrecto en " + archivo
                    + ", fila " + numeroFila
                    + ". Se esperaban " + esperada
                    + " columnas y se encontraron "
                    + fila.size() + ".");
        }
    }

    private static int entero(String valor) {
        return Integer.parseInt(valor.trim());
    }

    private static String texto(int valor) {
        return String.valueOf(valor);
    }

    private static List<String> fila(String... valores) {

        List<String> resultado = new ArrayList<>();

        for (String valor : valores) {
            resultado.add(valor == null ? "" : valor);
        }

        return resultado;
    }

    private static IOException errorFila(
            String archivo,
            int numeroFila,
            RuntimeException causa) {

        return new IOException(
                "Error en " + archivo
                + ", fila " + numeroFila
                + ": " + causa.getMessage(),
                causa);
    }
}
