package Practica_15_Herencia_simple;
import java.util.ArrayList;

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
    
    // Método para agregar alumno
    public void agregarAlumno(Alumno alumno) {
        this.alumnos.add(alumno);
    }  
}
