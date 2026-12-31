package Practica_15_Herencia_simple;
import java.util.ArrayList;

// "extends" = herencia: un Alumno ES una Persona y suma sus propios datos
// GUÍA PASO A PASO de esta práctica:
// https://github.com/abaruj/icaro-testing-automation/blob/main/Clase_04_Programacion_orientada_a_objetos/Practica_15_Herencia_simple/README.md
// PASO 2: acá no se escribe nombre ni apellido porque ya vienen de Persona.
public class Alumno extends Persona {
    private String matricula;
    private Double nota;
    // ArrayList<String> es una lista de textos que puede crecer
    private ArrayList<String> materias;
    
    // Constructor vacío.
    // Ojo: no inicializa la lista, así que agregarMateria fallaría en un objeto creado así
    public Alumno() {
        super();
    }
    
    // Constructor con parámetros
    public Alumno(String nombre, String apellido, String matricula) {
        // super llama al constructor de Persona; tiene que ir en la primera línea
        super(nombre, apellido);
        this.matricula = matricula;
        // Valores iniciales que no llegan por parámetro: nota en 0 y lista vacía
        this.nota=0.0;
        this.materias=new ArrayList<>();
    }
    
    // Getters y Setters
    public String getMatricula() {
        return matricula;
    }
    
    public void setMatricula(String matricula) {
        this.matricula = matricula;
    }
    
    public Double getNota() {
        return nota;
    }
    
    public void setNota(Double nota) {
        this.nota = nota;
    }

    public ArrayList<String> getMaterias(){
        return materias;
    }

     public void setMaterias(ArrayList<String>materias){
        this.materias=materias;
    }
    
    // Método propio: agrega de a una materia a la lista
    public void agregarMateria(String materia){
        this.materias.add(materia);
    }
}
