package poo_unidad1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import modelo.Actor;
import modelo.Pelicula;

public class PeliculaTest {

    @Test
    public void crearPelicula() {

        Actor actor = new Actor("Johnny Deep");

        Pelicula pelicula =
                new Pelicula(
                        "Avatar",
                        125,
                        "Accion",
                        "20th Century Studios",
                        actor);

        assertEquals(
                "Avatar",
                pelicula.getTitulo());
    }
}
