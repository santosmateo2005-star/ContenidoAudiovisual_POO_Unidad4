package poo;

import uni1a.ContenidoAudiovisual;
import uni1a.Documental;
import uni1a.Pelicula;
import uni1a.SerieDeTV;

public class PruebaAudioVisual {

    public static void main(String[] args) {

        ContenidoAudiovisual[] contenidos =
                new ContenidoAudiovisual[3];

        contenidos[0] = new Pelicula(
                "Avatar",
                125,
                "Ciencia ficción",
                "20th Century Studios"
        );

        SerieDeTV serie = new SerieDeTV(
                "Game of Thrones",
                60,
                "Fantasía"
        );

        serie.agregarTemporada(1, 2011, 10);

        contenidos[1] = serie;

        contenidos[2] = new Documental(
                "Cosmos",
                45,
                "Ciencia",
                "Astronomía"
        );

        for (ContenidoAudiovisual contenido : contenidos) {
            contenido.mostrarDetalles();
        }
    }
}