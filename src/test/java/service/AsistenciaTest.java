package service;

import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.Assert.*;

public class AsistenciaTest {
    private Asistencia a;

    @Before
    public void before() {
        a = new Asistencia();
    }

    @Test
    public void testToString(){
        String esperado = "Asistencia(estudiantes=[])";
        String obtenido = a.toString();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testToStringEmptyWithL(){
        String esperado = "Asistencia(estudiantes=[])";
        String obtenido = a.toString();
        assertEquals( esperado, obtenido);
    }

    @Test
    public void testToStringEmpty(){
        String esperado = "Asistencia(estudiantes=[])";
        String obtenido = a.toString();
        assertEquals( esperado, obtenido);
    }

    @Test
    public void testToStringNotEmpty(){
        a.addEstudiante( new Estudiante() );
        String esperado = "Asistencia(estudiantes=[Estudiante(carnet=1000, nombre=null)])";
        String obtenido = a.toString();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testAddEstudiante() {
        Estudiante e = new Estudiante();
        a.addEstudiante( e );
        String esperado = "Asistencia(estudiantes=[Estudiante(carnet=1000, nombre=null)])";
        String obtenido = a.toString();
        assertEquals( esperado, obtenido );
    }

    @Test ( expected = MyException.class )
    public void testAddEstudianteNotNull () {
            a.addEstudiante(null );
    }

    @Test
    public void testMyExceptionM() {
       try {
           a.addEstudiante( null );
       } catch ( MyException ex ) {
           String esperado = "No se permiten estudiantes vacios";
           String obtenido = ex.getMessage();
           assertEquals( esperado, obtenido );
       }
    }

    @Test
    public void testSetEstudiantes () {
        List< Estudiante > lista = new ArrayList<>();
        Estudiante e = new Estudiante();
        lista.add( e );
        a.setEstudiantes( lista );

        String esperado = "Asistencia(estudiantes=[Estudiante(carnet=1000, nombre=null)])";
        String obtenido = a.toString();
        assertEquals( esperado, obtenido );
    }

    @Test
    public void testGetEstudiantes () {
        String esperado = "[]";
        String obtenido = a.getEstudiantes().toString();
        assertEquals( esperado, obtenido);
    }
}

