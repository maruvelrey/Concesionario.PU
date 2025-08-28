package concesionario;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class AutomovilTest {

    private Automovil auto;

    @Before
    public void before() {
        auto = new Automovil();
    }

    @Test
    public void testCambiarLlantaDelanteraPiloto() {
        Llanta esperado = new Llanta(20);

        Llanta[] nueva = auto.getLlantas();
        nueva[0] = esperado;
        auto.setLlantas( nueva );
        Llanta obtenido = auto.getLlantas()[0];
        assertEquals( esperado, obtenido );
    }


    @Test
    public void TestToString() {
        String esperado = "Automovil{TAM=4, llantas=[Llanta{rin=10}, Llanta{rin=10}, Llanta{rin=10}, Llanta{rin=10}]}";
        String obtenido = auto.toString();
        assertEquals( esperado, obtenido );
    }
}