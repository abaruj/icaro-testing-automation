package Practica_15_Herencia_simple;


public class NoDocente extends Persona {
  private String area;
    
    // Constructor vacío
    public NoDocente() {
        super();
    }
    
    // Constructor con parámetros
    public NoDocente(String nombre,  String apellido, String area) {
        super(nombre, apellido);
       this.area=area;
    }
    
    // Getters y Setters
    public String getArea(){
        return area;
    }

    public void setArea(String area){
        this.area=area;
    }
}
