package Practica_15_Herencia_simple;
import java.util.ArrayList;

// Un Profesor es una Persona que además tiene una lista de alumnos (objetos dentro de objetos)
// GUÍA PASO A PASO de esta práctica:
// https://github.com/abaruj/icaro-testing-automation/blob/main/Clase_04_Programacion_orientada_a_objetos/Practica_15_Herencia_simple/README.md
// PASO 3
public class Profesor extends Persona {
    // Una lista que guarda objetos Alumno
    private ArrayList<Alumno> alumnos;
    
    // Constructor vacío
    public Profesor() {
        super();
        this.alumnos = new ArrayList<>();
    }
    
    // Constructor con parámetros
    public Profesor(String nombre, String apellido) {
        super(nombre, apellido);
        this.alumnos = new ArrayList<>();
    }
    
    // Getters y Setters
    public ArrayList<Alumno> getAlumnos() {
        return alumnos;
    }
    
    public void setAlumnos(ArrayList<Alumno> alumnos) {
        this.alumnos = alumnos;
    }
    
    // Recibe un objeto Alumno completo y lo suma a la lista
    public void agregarAlumno(Alumno alumno) {
        this.alumnos.add(alumno);
    }  
}
