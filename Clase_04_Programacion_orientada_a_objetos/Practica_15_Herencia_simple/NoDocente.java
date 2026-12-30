package Practica_15_Herencia_simple;


// Otra clase hija de Persona: varias hijas y un mismo padre (herencia jerárquica)
public class NoDocente extends Persona {
  private String area;
    
    // Constructor vacío
    public NoDocente() {
        super();
    }
    
    // Constructor con parámetros: nombre y apellido van al padre, area se guarda acá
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
