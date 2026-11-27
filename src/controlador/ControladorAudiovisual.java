
package controlador;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

import persistencia.RepositorioContenidoCSV;
import uni1a.Actor;
import uni1a.ContenidoAudiovisual;
import uni1a.CursoOnline;
import uni1a.Documental;
import uni1a.Investigador;
import uni1a.Pelicula;
import uni1a.Podcast;
import uni1a.SerieDeTV;
import vista.VistaConsola;

public class ControladorAudiovisual {

    private final VistaConsola vista;
    private final RepositorioContenidoCSV repositorio;
    private final List<ContenidoAudiovisual> catalogo;

    public ControladorAudiovisual(
            VistaConsola vista,
            RepositorioContenidoCSV repositorio) {

        if (vista == null || repositorio == null) {
            throw new IllegalArgumentException(
                    "La vista y el repositorio son obligatorios.");
        }

        this.vista = vista;
        this.repositorio = repositorio;
        this.catalogo = new ArrayList<>();
    }

    // Inicia el sistema.
    public void iniciar() {

        if (!cargarCatalogo()) {
            return;
        }

        boolean ejecutando = true;

        while (ejecutando) {

            vista.mostrarMenu();
            int opcion = vista.solicitarOpcion();

            switch (opcion) {

                case 1:
                    crearPelicula();
                    guardarCatalogo();
                    break;

                case 2:
                    crearSerie();
                    guardarCatalogo();
                    break;

                case 3:
                    crearDocumental();
                    guardarCatalogo();
                    break;

                case 4:
                    crearPodcast();
                    guardarCatalogo();
                    break;

                case 5:
                    crearCursoOnline();
                    guardarCatalogo();
                    break;

                case 6:
                    vista.mostrarCatalogo(catalogo);
                    break;

                case 7:
                    consultarPorId();
                    break;

                case 8:
                    eliminarPorId();
                    guardarCatalogo();
                    break;

                case 0:
                    vista.mostrarMensaje(
                            "Gracias por utilizar el sistema.");
                    ejecutando = false;
                    break;

                default:
                    vista.mostrarMensaje("Opción no válida.");
            }
        }
    }

    private boolean cargarCatalogo() {

        try {
            catalogo.clear();
            catalogo.addAll(repositorio.cargarTodos());

            vista.mostrarMensaje(
                    "Se cargaron " + catalogo.size()
                    + " contenidos desde los archivos CSV.");

            return true;

        } catch (IOException excepcion) {

            vista.mostrarError(
                    "Error al cargar: " + excepcion.getMessage());

            return false;
        }
    }

    private void guardarCatalogo() {

        try {
            repositorio.guardarTodos(catalogo);

            vista.mostrarMensaje(
                    "Cambios guardados correctamente.");

        } catch (IOException excepcion) {

            vista.mostrarError(
                    "Error al guardar: " + excepcion.getMessage());
        }
    }

    private void crearPelicula() {

        String titulo = vista.solicitarCadena("Título: ");
        int duracion = vista.solicitarMayorACero("Duración: ");
        String genero = vista.solicitarCadena("Género: ");
        String estudio = vista.solicitarCadena("Estudio: ");

        Pelicula pelicula = new Pelicula(
                titulo, duracion, genero, estudio);

        int cantidad = vista.solicitarNoNegativo(
                "Cantidad de actores: ");

        for (int i = 1; i <= cantidad; i++) {

            String nombre = vista.solicitarCadena("Nombre: ");
            String nacionalidad =
                    vista.solicitarCadena("Nacionalidad: ");
            int edad = vista.solicitarMayorACero("Edad: ");

            pelicula.agregarActor(
                    new Actor(nombre, nacionalidad, edad));
        }

        catalogo.add(pelicula);

        vista.mostrarMensaje(
                "Película registrada. ID: " + pelicula.getId());
    }

    private void crearSerie() {

        String titulo = vista.solicitarCadena("Título: ");
        int duracion = vista.solicitarMayorACero("Duración: ");
        String genero = vista.solicitarCadena("Género: ");

        SerieDeTV serie = new SerieDeTV(
                titulo, duracion, genero);

        int cantidad = vista.solicitarNoNegativo(
                "Cantidad de temporadas: ");

        for (int i = 1; i <= cantidad; i++) {

            int numero = vista.solicitarMayorACero(
                    "Número de temporada: ");

            int anio = vista.solicitarMayorACero(
                    "Año de estreno: ");

            int episodios = vista.solicitarMayorACero(
                    "Número de episodios: ");

            serie.agregarTemporada(numero, anio, episodios);
        }

        catalogo.add(serie);

        vista.mostrarMensaje(
                "Serie registrada. ID: " + serie.getId());
    }

    private void crearDocumental() {

        String titulo = vista.solicitarCadena("Título: ");
        int duracion = vista.solicitarMayorACero("Duración: ");
        String genero = vista.solicitarCadena("Género: ");
        String tema = vista.solicitarCadena("Tema: ");

        Documental documental = new Documental(
                titulo, duracion, genero, tema);

        int cantidad = vista.solicitarNoNegativo(
                "Cantidad de investigadores: ");

        for (int i = 1; i <= cantidad; i++) {

            String nombre = vista.solicitarCadena("Nombre: ");
            String especialidad =
                    vista.solicitarCadena("Especialidad: ");
            String institucion =
                    vista.solicitarCadena("Institución: ");

            documental.agregarInvestigador(
                    new Investigador(nombre, especialidad, institucion));
        }

        catalogo.add(documental);

        vista.mostrarMensaje(
                "Documental registrado. ID: " + documental.getId());
    }

    private void crearPodcast() {

        String titulo = vista.solicitarCadena("Título: ");
        int duracion = vista.solicitarMayorACero("Duración: ");
        String genero = vista.solicitarCadena("Género: ");
        String presentador = vista.solicitarCadena("Presentador: ");
        String tematica = vista.solicitarCadena("Temática: ");
        int episodios = vista.solicitarNoNegativo("Episodios: ");
        String plataforma = vista.solicitarCadena("Plataforma: ");

        Podcast podcast = new Podcast(
                titulo, duracion, genero,
                presentador, tematica, episodios, plataforma);

        catalogo.add(podcast);

        vista.mostrarMensaje(
                "Podcast registrado. ID: " + podcast.getId());
    }

    private void crearCursoOnline() {

        String titulo = vista.solicitarCadena("Título: ");
        int duracion = vista.solicitarMayorACero("Duración: ");
        String genero = vista.solicitarCadena("Área de estudio: ");
        String instructor = vista.solicitarCadena("Instructor: ");
        String area = vista.solicitarCadena("Área de conocimiento: ");
        String nivel = vista.solicitarCadena("Nivel: ");
        int modulos = vista.solicitarMayorACero("Módulos: ");

        CursoOnline curso = new CursoOnline(
                titulo, duracion, genero,
                instructor, area, nivel, modulos);

        catalogo.add(curso);

        vista.mostrarMensaje(
                "Curso registrado. ID: " + curso.getId());
    }

    private void consultarPorId() {

        int id = vista.solicitarNoNegativo("Ingrese el ID: ");

        vista.mostrarContenido(buscarPorId(id));
    }

    private void eliminarPorId() {

        int id = vista.solicitarNoNegativo(
                "Ingrese el ID que desea eliminar: ");

        ContenidoAudiovisual contenido = buscarPorId(id);

        if (contenido == null) {

            vista.mostrarMensaje("Contenido no encontrado.");

        } else {

            catalogo.remove(contenido);

            vista.mostrarMensaje(
                    "Contenido eliminado correctamente.");
        }
    }

    private ContenidoAudiovisual buscarPorId(int id) {

        for (ContenidoAudiovisual contenido : catalogo) {

            if (contenido.getId() == id) {
                return contenido;
            }
        }

        return null;
    }
}
