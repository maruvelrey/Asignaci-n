package service;

import org.junit.Before;
import org.junit.Test;

import static org.junit.Assert.*;

public class EstudianteTest {

    private Estudiante est;

    @Before
    public void before()     {
        est = new Estudiante();
    }

    @Test
    public void testCarnet() {
        est.setCarnet(148796);
        int esperado = 148796;
        int obtenido = est.getCarnet();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testNombre() {
        est.setNombre("Juan");
        String esperado = "Juan";
        String obtenido = est.getNombre();
        assertEquals( esperado, obtenido );
    }
}