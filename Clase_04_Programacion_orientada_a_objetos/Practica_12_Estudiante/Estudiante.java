package Practica_12_Estudiante;
// Clase = molde. Define qué datos (atributos) y qué acciones (métodos) tendrá cada estudiante.
// No tiene main: no se ejecuta sola, la usan las prácticas 13 y 14.
public class Estudiante {
    // Atributos privados: solo se pueden usar dentro de esta clase
    private Integer id;
    private String nombreCompleto;
    private Float promedio;

    // Constructor vacío: crea el objeto sin datos (los atributos quedan en null).
    // El constructor se llama igual que la clase y no tiene tipo de retorno.
    public Estudiante(){}

    // Constructor completo: crea el objeto ya con sus datos
    public Estudiante(Integer id, String nombreCompleto, Float promedio){
        // "this.id" es el atributo del objeto; "id" es el dato que llega por parámetro
        this.id=id;
        this.nombreCompleto=nombreCompleto;
        this.promedio=promedio;
    }

    // Getter: devuelve el valor de un atributo privado.
    // Setter: lo modifica (void, no devuelve nada)

    public Integer getId(){
        return id;
    }

    // "void" significa "vacío": el método hace algo, pero no devuelve ningún valor, por eso no lleva return.
    // No es un método sin código: este guarda el id en el objeto.
    // Por eso no se puede escribir: Integer x = estudiante1.setId(5);
    public void setId(Integer id){
        this.id = id;
    }

    public String getNombreCompleto(){
        return nombreCompleto;
    }

    public void setNombreCompleto(String nombreCompleto){
        this.nombreCompleto=nombreCompleto;
    }

    public Float getPromedio(){
        return promedio;
    }

    public void setPromedio(Float promedio){
        this.promedio=promedio;
    }
}
