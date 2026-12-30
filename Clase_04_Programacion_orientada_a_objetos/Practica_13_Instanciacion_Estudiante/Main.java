// package: dónde vive esta clase (la carpeta)
package Practica_13_Instanciacion_Estudiante;

// import: trae la clase Estudiante, que está en otro package
import Practica_12_Estudiante.Estudiante;

 public class Main {
   public static void main(String[] args) {
        // Instanciar un objeto Estudiante con el constructor completo
        // "new" llama al constructor y crea el objeto (la instancia).
        // Los datos van en el mismo orden que los parámetros. La "f" de 8.5f indica que es un Float.
        Estudiante estudiante1 = new Estudiante(1001, "María González", 8.5F);

        // Mostrar los atributos del estudiante por consola
        // Se leen los datos con los getters, porque los atributos son privados
        System.out.println("===== DATOS DEL ESTUDIANTE =====");
        // Usamos get porque los atributos son private: solo se pueden usar dentro de Estudiante.
        // Sin el get (estudiante1.id) no compila: "id has private access in Estudiante".
        System.out.println("ID: " + estudiante1.getId());
        System.out.println("Nombre completo: " + estudiante1.getNombreCompleto());
        System.out.println("Promedio: " + estudiante1.getPromedio());

        // ===== TAREA: crear un segundo objeto =====
        // Crear estudiante2 usando la misma clase Estudiante, mostrar sus datos por consola y ejecutar.
        // Datos:
        //   ID: 1002
        //   Nombre completo: Lucas Pérez
        //   Promedio: 7.25
    }
}
