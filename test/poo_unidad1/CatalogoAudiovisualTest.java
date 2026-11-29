package poo_unidad1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import modelo.Actor;
import modelo.CatalogoAudiovisual;
import modelo.Pelicula;

public class CatalogoAudiovisualTest {

    @Test
    public void agregarContenido() {

        CatalogoAudiovisual catalogo =
                new CatalogoAudiovisual();

        Actor actor =
                new Actor("Johnny Deep");

        Pelicula pelicula =
                new Pelicula(
                        "Avatar",
                        125,
                        "Accion",
                        "20th Century Studios",
                        actor);

        catalogo.agregarContenido(0, pelicula);

        assertEquals(
                "Avatar",
                catalogo.getContenidos()[0].getTitulo());
    }
}