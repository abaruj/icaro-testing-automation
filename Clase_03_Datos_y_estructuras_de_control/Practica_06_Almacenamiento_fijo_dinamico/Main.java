package Practica_06_Almacenamiento_fijo_dinamico;
import java.util.ArrayList;

public class Main {
    public static void main(String[] args) {
        // Array (tamaño fijo)
        int[] temperaturas = {20, 25, 30};

        // Acceso por posición (empieza en 0) y longitud
        // Ejemplo: temperaturas de los últimos 3 días
        System.out.println("===== Array de temperaturas estático =====");
        System.out.println("Hace 2 dias (posicion 0): " + temperaturas[0] + "°C");
        System.out.println("Ayer (posicion 1): " + temperaturas[1] + "°C");
        System.out.println("Hoy (posicion 2): " + temperaturas[2] + "°C");
       // System.out.println("Hoy (posicion 2): " + temperaturas[6] + "°C");  //ejemplo que dará error


        // length nos dice cuántos elementos tiene el array, sin contarlos a mano.
        System.out.println("Cantidad de dias registrados: " + temperaturas.length);


        // ArrayList (tamaño dinámico)
        ArrayList<Integer> Lista = new ArrayList<>();

        Lista.add(7);
        Lista.add(8);
        Lista.add(9);

        System.out.println("===== Lista de temperaturas dinámica =====");
        System.out.println("Temp[0] = " + temperaturas[0]); //ejemplo con temperaturas
        System.out.println("Notas: " + Lista);  //ejemplo con notas
        System.out.println("Cantidad de notas: " + Lista.size());   // en la lista es size()

        // get(posición) devuelve el elemento de esa posición (también empieza en 0).
        // En el array usamos [ ], en la lista usamos get( ).
        System.out.println("Primera nota: " + Lista.get(0));   // 7
        System.out.println("Ultima nota: " + Lista.get(Lista.size() - 1));   // 9


        //eliminar elementos
        System.out.println("Antes de eliminar: " + Lista);   // [7, 8, 9]
        Lista.remove(Integer.valueOf(9));
        System.out.println("Despues de eliminar: " + Lista); // [7, 8]

    }
}
