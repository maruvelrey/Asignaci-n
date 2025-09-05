package service;

import lombok.Setter;
import lombok.ToString;
import lombok.Getter;

@ToString
@Getter
@Setter
public class Estudiante {
    private int carnet;
    private String nombre;

    public Estudiante( int carnet ){
        setCarnet( carnet );
    }

    public Estudiante(){
        this( 0 );
    }

    public void setCarnet( int carnet ){
        this.carnet = ( carnet > 0 ) ? carnet: 1000;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
}
