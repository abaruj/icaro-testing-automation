package Practica_15_Herencia_simple;

import java.util.ArrayList;

public class Alumno extends Persona {
    private String matricula;
    private Double nota;
    private ArrayList<String> materias;
    
    // Constructor vacío
    public Alumno() {
        super();
    }
    
    // Constructor con parámetros
    public Alumno(String nombre, String apellido, String matricula) {
        super(nombre, apellido);
        this.matricula = matricula;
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
    
    public void agregarMateria(String materia){
        this.materias.add(materia);
    }
}
