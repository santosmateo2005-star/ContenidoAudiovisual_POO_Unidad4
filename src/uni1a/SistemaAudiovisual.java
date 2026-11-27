
package uni1a;

import java.nio.file.Paths;

import controlador.ControladorAudiovisual;
import persistencia.RepositorioContenidoCSV;
import vista.VistaConsola;

public class SistemaAudiovisual {

    public static void main(String[] args) {

        VistaConsola vista = new VistaConsola();

        RepositorioContenidoCSV repositorio =
                new RepositorioContenidoCSV(Paths.get("data"));

        ControladorAudiovisual controlador =
                new ControladorAudiovisual(vista, repositorio);

        controlador.iniciar();
    }
}
