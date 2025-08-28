package concesionario;

import org.junit.Before;
import org.junit.Test;
import static org.junit.Assert.*;

public class LlantaTest {

    private Llanta llanta;

    @Before
    public void before() {
        llanta = new Llanta();
    }

    @Test
    public void testSetRinNegativo() {
        llanta.setRin(-5);
        int esperado = 10;
        int obtenido =llanta.getRin();
        assertEquals( esperado , obtenido );
    }

    @Test
    public void testSetRin() {
        int val = 12;
        llanta.setRin( val );
        int esperado = val;
        int obtenido =llanta.getRin();
        assertEquals( esperado , obtenido );
    }

    @Test
    public void testGetRin() {
        int esperado = 10;
        int obtenido =llanta.getRin();
        assertEquals( esperado , obtenido );
    }

}
