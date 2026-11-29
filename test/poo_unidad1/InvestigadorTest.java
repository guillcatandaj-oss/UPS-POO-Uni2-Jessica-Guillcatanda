package poo_unidad1;

import static org.junit.jupiter.api.Assertions.assertEquals;
import org.junit.jupiter.api.Test;

import modelo.Investigador;

public class InvestigadorTest {

    @Test
    public void crearInvestigador() {

        Investigador investigador =
                new Investigador("Alex Gibney") ;

        assertEquals(
                "Alex Gibney",
                investigador.getNombre()) ;
    }
}