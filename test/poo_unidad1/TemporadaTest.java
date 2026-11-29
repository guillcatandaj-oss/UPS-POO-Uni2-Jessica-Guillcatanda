package poo_unidad1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import modelo.Temporada;

public class TemporadaTest {

    @Test
    public void crearTemporada() {

        Temporada temporada =
                new Temporada(8);

        assertEquals(
                8,
                temporada.getNumero());
    }
}