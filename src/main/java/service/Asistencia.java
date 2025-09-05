package service;

import lombok.Setter;
import lombok.ToString;
import lombok.Getter;

import java.util.LinkedList;
import java.util.List;


@ToString
//@Getter
//@Setter
public class Asistencia {
    private List<Estudiante> estudiantes;

    public Asistencia(){
        estudiantes = new LinkedList<>();
    }

    public List<Estudiante> getEstudiantes() {
        return estudiantes;
    }

    public void setEstudiantes(List<Estudiante> estudiantes) {
        this.estudiantes = estudiantes;
    }

    public void addEstudiante(Estudiante e) throws MyException {
        if ( null == e )
            throw new MyException( "No se permiten estudiantes vacios");
        estudiantes.add( e );
    }
}

class MyException extends RuntimeException {
    public MyException(  String nombre ) {
        super( nombre );
    }
}
