package Practica_15_Herencia_simple;

// Clase padre: reúne lo que tienen en común Alumno, Profesor y NoDocente
public class Persona {
  private String nombre;
  private String apellido;

  // Constructor vacío
  public Persona(){}

  // Constructor con parámetros: las clases hijas lo llaman con super(...)
  public Persona(String nombre,String apellido){
    this.nombre=nombre;
    this.apellido=apellido;
  }

  // Las hijas heredan estos métodos públicos.
  // Los atributos son private: ni las hijas los usan directo, lo hacen con getters y setters
  public String getNombre(){
    return nombre;
  }

  public void setNombre(String nombre){
    this.nombre=nombre;
  }

  public String getApellido(){
    return apellido;
  }

  public void setApellido(String apellido){
    this.apellido=apellido;
  }
}
