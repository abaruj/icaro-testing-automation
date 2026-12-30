package Practica_15_Herencia_simple;
import java.util.ArrayList;

// Un Profesor es una Persona que además tiene una lista de alumnos (objetos dentro de objetos)
public class Profesor extends Persona {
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
